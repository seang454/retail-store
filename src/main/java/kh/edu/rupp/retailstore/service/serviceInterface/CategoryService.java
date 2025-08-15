package kh.edu.rupp.retailstore.service.serviceInterface;
import kh.edu.rupp.retailstore.dto.brand.BrandCreateRequest;
import kh.edu.rupp.retailstore.dto.brand.BrandUpdateRequest;
import kh.edu.rupp.retailstore.dto.category.CategoryCreateRequest;
import kh.edu.rupp.retailstore.dto.category.CategoryResponse;
import kh.edu.rupp.retailstore.dto.category.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse insertNewCategory(CategoryCreateRequest categoryCreateRequest);
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategoryByUuid(String uuid);
    CategoryResponse getCategoryByCategoryName(String brandName);
    void deleteCategoryByUuid(String uuid);
    CategoryResponse updateCategoryByUuid(String uuid, UpdateCategoryRequest updateCategoryRequest);
    List<CategoryResponse> searchCategoryBySlug(String slug);
}
