package id.biz.tokopaksury.productservice.product.dto;

import id.biz.tokopaksury.productservice.product.ProductStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ProductUpdateRequest(
        @NotBlank @Size(max = 200) String name,
        String description,
        @NotNull @PositiveOrZero Long price,
        ProductStatus status,
        UUID categoryUuid) {}
