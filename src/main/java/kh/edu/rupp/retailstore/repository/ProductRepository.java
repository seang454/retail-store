package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    boolean existsByProductIdAndIsDeletedFalse(Integer productId);
    boolean existsByProductNameIgnoreCaseAndIsDeletedFalse(String productName);
    boolean existsByBrand_BrandIdAndIsDeletedFalse(Integer brandId);
    boolean existsByCategory_CategoryIdAndIsDeletedFalse(Integer categoryId);
    Product findByCategory_CategoryIdAndBrand_BrandIdAndBrand_BrandIdAndIsDeletedFalse(Integer category_categoryId, Integer brand_brandId, Integer brand_brandId2);
    Product getProductByProductIdAndIsDeletedFalse(Integer productId);
    Product findByProductIdAndIsDeletedFalse(Integer productId);
    List<Product> findByProductNameAndIsDeletedFalse(String productName);
    Product findByUuidAndIsDeletedFalse(String uuid);
}
