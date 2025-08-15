package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "orderItems")
public class OrderItem {
    @Id
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private  Product product;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private double Price;

    @Column(nullable = false)
    private double discount;

    @Column(nullable = false)
    private boolean isDeleted;
}

