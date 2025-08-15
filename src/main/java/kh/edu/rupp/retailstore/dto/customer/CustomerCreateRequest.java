package kh.edu.rupp.retailstore.dto.customer;

import java.sql.Date;

public record CustomerCreateRequest(
        String numberPhone,
        Date insertedDate
) {
}
