package id.biz.tokopaksury.productservice.category;

import id.biz.tokopaksury.productservice.category.dto.CategoryRequest;
import id.biz.tokopaksury.productservice.category.dto.CategoryResponse;
import id.biz.tokopaksury.productservice.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public List<CategoryResponse> list() {
        return repository.findAll(Sort.by("name")).stream().map(mapper::toResponse).toList();
    }

    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        String slug = slugify(request.name());
        if (repository.existsBySlug(slug)) {
            throw new ConflictException("Kategori dengan slug '" + slug + "' sudah ada");
        }
        Category category = mapper.toEntity(request);
        category.setSlug(slug);
        return mapper.toResponse(repository.save(category));
    }

    private static String slugify(String name) {
        return Normalizer.normalize(name, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
