package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Setter
@Getter
@Entity
@Table(name = "roles")
public class Role {

    @Id
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String name; // e.g., ROLE_USER, ROLE_ADMIN


    @Column(nullable = false)
    private boolean deleted;

    private String slug;

    @ManyToMany(mappedBy = "roles")
    private Set<User> users;

}

