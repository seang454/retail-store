package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "brands")
public class Brand {
    @Id
    private Integer brandId;

    @Column(nullable = false)
    private String uuid;

    @Column(length = 50, nullable = false, unique = true)
    private String brandName;

    @Column(nullable = false)
    private Boolean isDeleted;

    private String slug;

    @OneToMany(mappedBy = "brand")
    private List<Product> products;
}

