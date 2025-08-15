package kh.edu.rupp.retailstore.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "users")
@ToString
public class User implements UserDetails {

    @Id
    private Integer id;

    @Column(nullable = false)
    private String uuid;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(nullable = false)
    @NotBlank(message = "email is required")
    private String email;

    private String image;

    @NotBlank(message = "Password is required")
//    @Pattern(
//            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z\\d])[A-Za-z\\d!@#$%^&*()_+\\-=]{8,20}$",
//            message = "Password must be 8–20 characters long and include uppercase, lowercase, number, and special character"
//    )

    @Column(nullable = false)
    private String password;

    private String slug;


    @Column(nullable = false)
    private boolean deleted;

    private String street;
    private String city;
    private String state;

    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private Customer customer;

    @Column(nullable = false)
    private String zipCode;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles", // join table
            joinColumns = @JoinColumn(name = "user_id"), // foreign key to User
            inverseJoinColumns = @JoinColumn(name = "role_id") // foreign key to Role
    )
    private Set<Role> roles;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream().map(role -> new SimpleGrantedAuthority(role.getName())).toList();
    }

    @Override
    public String getUsername() {
        return "";
    }

    public static String toSlug(String firstName, String lastName) {
        String fullName = firstName + " " + lastName;
        return fullName
                .trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")   // remove special characters
                .replaceAll("\\s+", "-");          // replace spaces with hyphens
    }
}

