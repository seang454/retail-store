package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "products")
public class Product {
    @Id
    private Integer productId;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String productName;

    @ManyToOne
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @OneToMany(mappedBy = "product")
    private List<OrderItem> orderItems;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(nullable = false)
    private Date modelYear;

    @Column(nullable = false)
    private Double productPrice;

    @Column(nullable = false)
    private Boolean isDeleted;

    private String slug;

    @OneToOne(mappedBy = "product",cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private Stock stocks;
}

