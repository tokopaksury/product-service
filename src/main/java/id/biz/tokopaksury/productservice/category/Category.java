package id.biz.tokopaksury.productservice.category;

import id.biz.tokopaksury.productservice.common.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "categories")
@Getter
@Setter
public class Category extends BaseEntity {
    @Column(nullable = false) private String name;
    @Column(nullable = false) private String slug;
}
