package id.biz.tokopaksury.productservice.product;

import id.biz.tokopaksury.productservice.category.Category;
import id.biz.tokopaksury.productservice.category.CategoryRepository;
import id.biz.tokopaksury.productservice.common.dto.BatchLookupResponse;
import id.biz.tokopaksury.productservice.common.dto.PageResponse;
import id.biz.tokopaksury.productservice.exception.BusinessRuleException;
import id.biz.tokopaksury.productservice.exception.ConflictException;
import id.biz.tokopaksury.productservice.exception.NotFoundException;
import id.biz.tokopaksury.productservice.product.dto.ProductRequest;
import id.biz.tokopaksury.productservice.product.dto.ProductResponse;
import id.biz.tokopaksury.productservice.product.dto.ProductUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper mapper;

    public PageResponse<ProductResponse> search(String q, UUID categoryUuid, Pageable pageable) {
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();
        if (q != null && !q.isBlank()) {
            String like = "%" + q.trim().toLowerCase() + "%";
            spec = spec.and((root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("name")), like),
                    cb.like(cb.lower(root.get("sku")), like)));
        }
        if (categoryUuid != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category").get("uuid"), categoryUuid));
        }
        return PageResponse.of(repository.findAll(spec, pageable).map(mapper::toResponse));
    }

    public ProductResponse get(UUID uuid) {
        return mapper.toResponse(find(uuid));
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (repository.existsBySku(request.sku())) {
            throw new ConflictException("SKU '" + request.sku() + "' sudah dipakai");
        }
        Product product = mapper.toEntity(request);
        product.setCategory(resolveCategory(request.categoryUuid()));
        return mapper.toResponse(repository.save(product));
    }

    @Transactional
    public ProductResponse update(UUID uuid, ProductUpdateRequest request) {
        Product product = find(uuid);
        mapper.update(request, product);
        if (request.categoryUuid() != null) {
            product.setCategory(resolveCategory(request.categoryUuid()));
        }
        return mapper.toResponse(product);   // dirty checking, tidak perlu save()
    }

    @Transactional
    public void deactivate(UUID uuid) {
        find(uuid).setStatus(ProductStatus.INACTIVE);
    }

    public BatchLookupResponse batchLookup(List<UUID> uuids) {
        List<Product> found = repository.findByUuidIn(uuids);
        Set<UUID> foundIds = found.stream().map(Product::getUuid).collect(Collectors.toSet());
        List<UUID> notFound = uuids.stream().filter(u -> !foundIds.contains(u)).distinct().toList();
        return new BatchLookupResponse(found.stream().map(mapper::toResponse).toList(), notFound);
    }

    private Product find(UUID uuid) {
        return repository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Produk " + uuid + " tidak ditemukan"));
    }

    private Category resolveCategory(UUID categoryUuid) {
        if (categoryUuid == null) return null;
        return categoryRepository.findByUuid(categoryUuid)
                .orElseThrow(() -> new BusinessRuleException("Kategori " + categoryUuid + " tidak ada"));
    }
}
