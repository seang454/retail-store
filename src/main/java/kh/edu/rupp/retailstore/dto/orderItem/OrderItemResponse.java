package kh.edu.rupp.retailstore.dto.orderItem;

public record OrderItemResponse(
        String id,
        Double discount,
        Integer orderId,
        Integer productId,
        Integer quantity,
        String uuid,
        String price

) {

}
