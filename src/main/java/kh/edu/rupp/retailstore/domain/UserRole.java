package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import kh.edu.rupp.retailstore.domain.id.UserRoleId;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.sql.Date;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "user_roles")
public class UserRole {

    @EmbeddedId
    private UserRoleId userRoleId = new UserRoleId();

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private boolean deleted;

    private Date assignedDate;
    @ManyToOne(cascade = CascadeType.ALL)
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(cascade = CascadeType.ALL)
    @MapsId("roleId")
    @JoinColumn(name = "role_id")
    private Role role;

    // Optional extra fields

    // Getters and setters
}

