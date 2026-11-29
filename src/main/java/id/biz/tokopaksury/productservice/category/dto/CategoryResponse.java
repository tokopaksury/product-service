package id.biz.tokopaksury.productservice.category.dto;

import java.util.UUID;

public record CategoryResponse(UUID uuid, String name, String slug) {}
