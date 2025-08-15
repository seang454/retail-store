package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Product;
import kh.edu.rupp.retailstore.dto.product.ProductCreateRequest;
import kh.edu.rupp.retailstore.dto.product.ProductResponse;
import kh.edu.rupp.retailstore.dto.product.UpdateProductRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel="spring")
public interface ProductMapper {

    ProductResponse fromProduct(Product product);
    Product toProduct(ProductCreateRequest productCreateRequest);
    void updateProduct(@MappingTarget Product product, UpdateProductRequest updateProductRequest);

}
