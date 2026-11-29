package id.biz.tokopaksury.productservice.common;

import id.biz.tokopaksury.productservice.common.dto.BatchLookupRequest;
import id.biz.tokopaksury.productservice.common.dto.BatchLookupResponse;
import id.biz.tokopaksury.productservice.product.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/products")
@RequiredArgsConstructor
public class InternalProductController {
    private final ProductService service;

    @PostMapping("/batch-lookup")
    BatchLookupResponse batchLookup(@Valid @RequestBody BatchLookupRequest request) {
        return service.batchLookup(request.uuids());
    }
}