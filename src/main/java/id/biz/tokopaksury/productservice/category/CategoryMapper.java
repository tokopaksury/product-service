package id.biz.tokopaksury.productservice.category;

import id.biz.tokopaksury.productservice.category.dto.CategoryRequest;
import id.biz.tokopaksury.productservice.category.dto.CategoryResponse;
import id.biz.tokopaksury.productservice.common.IgnoreBaseFields;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CategoryMapper {
    CategoryResponse toResponse(Category category);

    @IgnoreBaseFields
    @Mapping(target = "slug", ignore = true)          // dibuat di service dari name
    Category toEntity(CategoryRequest request);
}
