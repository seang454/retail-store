package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "categories")
public class Category {
    @Id
    private Integer categoryId;

    @Column(nullable = false)
    private String uuid;

    @Column(length = 50, nullable = false)
    private String categoryName;

    @Column(nullable = false)
    private Boolean isDeleted;

    private String slug;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}

