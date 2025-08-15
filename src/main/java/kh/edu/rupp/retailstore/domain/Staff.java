package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "staffs")
public class Staff {
    @Id
    private Integer staffId;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private Boolean isDeleted;


    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne
    @JoinColumn(name = "manager_id", nullable = false)
    private User manager;

    @OneToMany(mappedBy = "staff")
    private List<Order> orders;
}

