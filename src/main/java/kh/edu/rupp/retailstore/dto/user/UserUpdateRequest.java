package kh.edu.rupp.retailstore.dto.user;

public record UserUpdateRequest(
        String firstName,
        String lastName,
        String email,
        String phone,
        String state,
        String street,
        String city,
        String zipCode
) {
}
