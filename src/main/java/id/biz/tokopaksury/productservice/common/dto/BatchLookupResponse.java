package id.biz.tokopaksury.productservice.common.dto;

import id.biz.tokopaksury.productservice.product.dto.ProductResponse;

import java.util.List;
import java.util.UUID;

public record BatchLookupResponse(List<ProductResponse> items, List<UUID> notFound) {}
