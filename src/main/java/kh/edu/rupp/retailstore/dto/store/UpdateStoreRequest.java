package kh.edu.rupp.retailstore.dto.store;

public record UpdateStoreRequest(
        String storeName,
        String email,
        String  phone,
        String state,
        String street,
        String city,
        String zipCode
) {
}
