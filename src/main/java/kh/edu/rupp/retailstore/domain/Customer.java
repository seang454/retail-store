package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    private Integer customerId;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private boolean isDeleted;

    private Date insertedDate;

    private String slug;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private User user;

    @OneToMany(mappedBy = "customer",fetch = FetchType.EAGER)
    private List<Order> orders;
}

