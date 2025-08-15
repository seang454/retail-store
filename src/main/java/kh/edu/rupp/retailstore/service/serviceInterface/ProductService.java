package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.product.ProductCreateRequest;
import kh.edu.rupp.retailstore.dto.product.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createProduct(ProductCreateRequest productCreateRequest);
    ProductResponse updateProduct(ProductCreateRequest productCreateRequest);
    void deleteProduct();
    ProductResponse getProductByProductId(Integer productId);
    ProductResponse getProductByUuid(String uuid);
    List<ProductResponse> getAllProducts();
    List<ProductResponse> getProductsByCategory(String category);

}
