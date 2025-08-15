package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.domain.Stock;
import kh.edu.rupp.retailstore.dto.stock.UpdateStockRequest;

public interface StockService {
    void updateStockByProductId(int productId, UpdateStockRequest updateStockRequest);
    void deleteStockByProductId(int productId);
}
