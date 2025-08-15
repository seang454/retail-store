package kh.edu.rupp.retailstore.dto.store;

public record StoreCreateRequest(
        String storeName,
        String email,
        String  phone,
        String state,
        String street,
        String city,
        String zipCode
) {
}
