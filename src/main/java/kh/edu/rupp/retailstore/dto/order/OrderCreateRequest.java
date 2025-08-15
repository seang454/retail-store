package kh.edu.rupp.retailstore.dto.order;

import java.sql.Date;

public record OrderCreateRequest(
        Integer customerId,
        Integer staffId,
        Integer orderId,
        Date orderDate,
        String orderStatus,
        Date requiredDate,
        Date shippedDate,
        boolean isDeleted
) {
}
