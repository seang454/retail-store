package kh.edu.rupp.retailstore.dto.product;

import java.sql.Date;

public record ProductResponse(
        Integer productId,
        String uuid,
        String productName,
        Integer brandId,
        Integer categoryId,
        Date modelYear,
        Double productPrice,
        String slug,
        Boolean isDeleted
) {
}
