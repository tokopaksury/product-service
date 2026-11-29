package id.biz.tokopaksury.productservice.product;

import id.biz.tokopaksury.productservice.common.dto.PageResponse;
import id.biz.tokopaksury.productservice.product.dto.ProductRequest;
import id.biz.tokopaksury.productservice.product.dto.ProductResponse;
import id.biz.tokopaksury.productservice.product.dto.ProductUpdateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @GetMapping
    PageResponse<ProductResponse> list(@RequestParam(required = false) String q,
                                       @RequestParam(required = false) UUID categoryUuid,
                                       @RequestParam(defaultValue = "0") @Min(0) int page,
                                       @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
        return service.search(q, categoryUuid,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
    }

    @GetMapping("/{uuid}")
    ProductResponse get(@PathVariable UUID uuid) {
        return service.get(uuid);
    }

    @PostMapping
    ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        ProductResponse created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{uuid}").buildAndExpand(created.uuid()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{uuid}")
    ProductResponse update(@PathVariable UUID uuid,
                           @Valid @RequestBody ProductUpdateRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deactivate(@PathVariable UUID uuid) {
        service.deactivate(uuid);
    }
}