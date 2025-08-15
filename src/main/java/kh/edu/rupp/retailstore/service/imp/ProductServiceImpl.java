package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Brand;
import kh.edu.rupp.retailstore.domain.Category;
import kh.edu.rupp.retailstore.domain.Product;
import kh.edu.rupp.retailstore.domain.Stock;
import kh.edu.rupp.retailstore.dto.product.ProductCreateRequest;
import kh.edu.rupp.retailstore.dto.product.ProductResponse;
import kh.edu.rupp.retailstore.mapper.ProductMapper;
import kh.edu.rupp.retailstore.repository.BrandRepository;
import kh.edu.rupp.retailstore.repository.CategoryRepository;
import kh.edu.rupp.retailstore.repository.ProductRepository;
import kh.edu.rupp.retailstore.repository.StockRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.ProductService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final ProductMapper productMapper;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    @Override
    public ProductResponse createProduct(ProductCreateRequest productCreateRequest) {
        int id;
        do {
            id = new Random().nextInt(10000);
        }while (productRepository.existsByProductIdAndIsDeletedFalse(id));
        String uuid;
        do {
            uuid = UUID.randomUUID().toString();
        }while (productRepository.existsByUuidAndIsDeletedFalse(uuid));
        if (productRepository.existsByProductNameIgnoreCaseAndIsDeletedFalse(productCreateRequest.productName()) && productRepository.existsByCategory_CategoryIdAndIsDeletedFalse(productCreateRequest.categoryId()) && productRepository.existsByBrand_BrandIdAndIsDeletedFalse(productCreateRequest.brandId())) {
            Product product = productRepository.findByCategory_CategoryIdAndBrand_BrandIdAndBrand_BrandIdAndIsDeletedFalse(productCreateRequest.categoryId(), productCreateRequest.brandId(), productCreateRequest.brandId());
            Stock stock = stockRepository.findByProduct_ProductIdAndIsDeletedFalse(product.getProductId());
            stock.setQuantity(stock.getQuantity() + 1);
            stockRepository.save(stock);
            throw new ResponseStatusException(HttpStatus.OK, "Product " + productCreateRequest.productName() + " has been increased by 1");
        }

        Brand brand = brandRepository.findByBrandIdAndIsDeletedFalse(productCreateRequest.brandId());
        Category category = categoryRepository.findByCategoryIdAndIsDeletedFalse(productCreateRequest.categoryId());

        Product product = productMapper.toProduct(productCreateRequest);
        product.setProductId(id);
        product.setUuid(uuid);
        product.setSlug(GenerateSlugWithName.generateSlug(productCreateRequest.productName()));
        product.setIsDeleted(false);
        product.setCategory(category);
        product.setBrand(brand);
        return null;
    }

    @Override
    public ProductResponse updateProduct(ProductCreateRequest productCreateRequest) {
        return null;
    }

    @Override
    public void deleteProduct() {

    }

    @Override
    public ProductResponse getProductByProductId(Integer productId) {
        return null;
    }

    @Override
    public ProductResponse getProductByUuid(String uuid) {
        return null;
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return List.of();
    }

    @Override
    public List<ProductResponse> getProductsByCategory(String category) {
        return List.of();
    }
}
