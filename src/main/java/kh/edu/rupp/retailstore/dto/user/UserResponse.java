package kh.edu.rupp.retailstore.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import kh.edu.rupp.retailstore.dto.role.RoleResponse;

import java.util.List;
import java.util.Set;

public record UserResponse(
        String id,
        String uuid,
        String firstName,
        String lastName,


        String email,
        String phone,
        String state,
        String street,
        String city,
        String zipCode,
        String slug,
        List<RoleResponse> roles
) {
}
