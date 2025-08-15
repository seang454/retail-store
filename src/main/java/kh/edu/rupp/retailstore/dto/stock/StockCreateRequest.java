package kh.edu.rupp.retailstore.dto.stock;

public record StockCreateRequest(
        Integer productId,
        Integer StoreId,
        boolean isDeleted
) {

}
