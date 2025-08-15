package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private Integer orderId;

    @Column(nullable = false)
    private String uuid;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private String orderStatus;

    @NotBlank(message = "order date required")
    private LocalDate orderDate;

    @NotBlank(message = "required Date is required ")
    private LocalDate requiredDate;

    private LocalDate shippedDate;

    @Column(nullable = false)
    private boolean isDeleted;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staff staff;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items;
}

