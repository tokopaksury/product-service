package id.biz.tokopaksury.productservice.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository
        extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    Optional<Product> findByUuid(UUID uuid);
    boolean existsBySku(String sku);
    List<Product> findByUuidIn(Collection<UUID> uuids);
}