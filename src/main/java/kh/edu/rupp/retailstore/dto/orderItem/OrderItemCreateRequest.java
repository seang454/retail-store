package kh.edu.rupp.retailstore.dto.orderItem;

public record OrderItemCreateRequest(
        Double discount,
        Integer orderId,
        Integer productId,
        Integer quantity,
        Boolean isDeleted
) {
}
