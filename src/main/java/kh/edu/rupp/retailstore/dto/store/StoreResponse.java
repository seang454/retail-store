package kh.edu.rupp.retailstore.dto.store;

public record StoreResponse(
        String storeId,
        String uuid,
        String storeName,
        String email,
        String  phone,
        String state,
        String street,
        String city,
        String zipCode,
        String slug
) {
}
