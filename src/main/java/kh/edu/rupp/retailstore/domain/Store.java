package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "stores")
public class Store {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY) //cause Row was updated or deleted by another transaction "insert id manually"
    private Integer storeId;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String storeName;

    @Column(nullable = false,unique = true)
    private String phone;

    @Column(nullable = false)
    private String email;

    private String street;
    private String city;
    private String state;
    private String slug;

    @Column(nullable = false)
    private String zipCode;

    @Column(nullable = false)
    private Boolean isDeleted;

    @OneToMany(mappedBy = "store",fetch = FetchType.EAGER)
    private List<Staff> staffs;

    @OneToMany(mappedBy = "store",fetch = FetchType.EAGER)
    private List<Order> orders;

    @OneToMany(mappedBy = "store",fetch = FetchType.EAGER)
    private List<Stock> stocks;
}

