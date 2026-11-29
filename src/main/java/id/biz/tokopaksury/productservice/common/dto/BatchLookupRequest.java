package id.biz.tokopaksury.productservice.common.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record BatchLookupRequest(
        @NotEmpty @Size(max = 100) List<UUID> uuids) {}