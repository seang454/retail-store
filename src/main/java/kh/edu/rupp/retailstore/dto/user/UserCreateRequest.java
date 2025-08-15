package kh.edu.rupp.retailstore.dto.user;

import java.util.List;
import java.util.Set;

public record UserCreateRequest(
        String firstName,
        String lastName,
        String email,
        String password,
        String phone,
        String state,
        String street,
        String city,
        String zipCode

) {
}
