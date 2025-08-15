package kh.edu.rupp.retailstore.dto.product;

import java.sql.Date;

public record UpdateProductRequest(
        String productName,
        Integer brandId,
        Integer categoryId,
        Date modelYear,
        Double ProductPrice
) {
}
