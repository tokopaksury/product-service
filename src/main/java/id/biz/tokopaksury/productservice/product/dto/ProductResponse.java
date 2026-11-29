package id.biz.tokopaksury.productservice.product.dto;

import id.biz.tokopaksury.productservice.product.ProductStatus;

import java.util.UUID;

public record ProductResponse(
        UUID uuid, String sku, String name, String description,
        long price, String currency, ProductStatus status, UUID categoryUuid) {}