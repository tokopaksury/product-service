package id.biz.tokopaksury.productservice.product;

import id.biz.tokopaksury.productservice.common.IgnoreBaseFields;
import id.biz.tokopaksury.productservice.product.dto.ProductRequest;
import id.biz.tokopaksury.productservice.product.dto.ProductResponse;
import id.biz.tokopaksury.productservice.product.dto.ProductUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ProductMapper {

    @Mapping(target = "categoryUuid", source = "category.uuid")
    ProductResponse toResponse(Product product);

    @IgnoreBaseFields
    @Mapping(target = "currency", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "category", ignore = true)      // di-resolve di service lewat categoryUuid
    Product toEntity(ProductRequest request);

    @IgnoreBaseFields
    @Mapping(target = "sku", ignore = true)
    @Mapping(target = "currency", ignore = true)
    @Mapping(target = "category", ignore = true)
    void update(ProductUpdateRequest request, @MappingTarget Product product);
}