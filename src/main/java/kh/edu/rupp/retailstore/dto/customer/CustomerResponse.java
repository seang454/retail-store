package kh.edu.rupp.retailstore.dto.customer;

import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.dto.order.OrderResponse;
import kh.edu.rupp.retailstore.dto.user.UserResponse;

import java.sql.Date;
import java.util.List;

public record CustomerResponse(
        Integer customerId,
        UserResponse user,
        String uuid,
        Date insertedDate,
        String slug,
        List<OrderResponse> orders
) {
}
