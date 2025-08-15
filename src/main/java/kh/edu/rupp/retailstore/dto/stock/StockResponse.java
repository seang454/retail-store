package kh.edu.rupp.retailstore.dto.stock;

public record StockResponse(
        String uuid,
        Integer productId,
        Integer StoreId,
        Integer Quantity,
        boolean isDeleted
) {
}
