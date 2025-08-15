package kh.edu.rupp.retailstore.dto.order;

import java.sql.Date;

public record OrderResponse(
        Integer orderId,
        Date orderDate,
        Date orderStatus,
        Date requiredDat,
        Date shippedDate,
        Integer customerId,
        Integer staffId,
        Integer storeId,
        String uuid
) {

}
