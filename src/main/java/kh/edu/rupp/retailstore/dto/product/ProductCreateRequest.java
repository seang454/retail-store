package kh.edu.rupp.retailstore.dto.product;

import java.sql.Date;

public record ProductCreateRequest(
        String productName,
        Integer brandId,
        Double productPrice,
        Integer categoryId,
        Date modelYear
) {
}
