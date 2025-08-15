package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import kh.edu.rupp.retailstore.domain.id.StockId;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stocks")
public class Stock {
    @Id
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    @Column(nullable = false)
    private Boolean isDeleted;

    @OneToOne
    @MapsId
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;
}

