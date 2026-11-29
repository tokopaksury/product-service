package id.biz.tokopaksury.productservice.product;

import id.biz.tokopaksury.productservice.category.Category;
import id.biz.tokopaksury.productservice.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product extends BaseEntity {
    @Column(nullable = false, updatable = false) private String sku;
    @Column(nullable = false) private String name;
    private String description;
    @Column(nullable = false) private long price;
    @Column(nullable = false, length = 3) private String currency = "IDR";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false) private ProductStatus status = ProductStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
}