package kh.edu.rupp.retailstore.service.imp;
import kh.edu.rupp.retailstore.domain.Category;
import kh.edu.rupp.retailstore.dto.category.CategoryCreateRequest;
import kh.edu.rupp.retailstore.dto.category.CategoryResponse;
import kh.edu.rupp.retailstore.dto.category.UpdateCategoryRequest;
import kh.edu.rupp.retailstore.mapper.CategoryMapper;
import kh.edu.rupp.retailstore.repository.CategoryRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.CategoryService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    public CategoryResponse insertNewCategory(CategoryCreateRequest categoryCreateRequest) {
        if (categoryRepository.existsByCategoryNameIgnoreCaseAndIsDeletedFalse(categoryCreateRequest.categoryName())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category " + categoryCreateRequest.categoryName() + " already exists");
        }
        Category category = categoryMapper.toCategory(categoryCreateRequest);
        String uuid;
        do {
            uuid = UUID.randomUUID().toString();
        }while (categoryRepository.existsByUuidAndIsDeletedFalse(uuid));
        if (uuid==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "System have a bit error to generate Category to System. Please try again!");
        }
        int categoryId;
        do {
            categoryId = new Random().nextInt(10000);
        }while (categoryRepository.existsByCategoryIdAndIsDeletedFalse(categoryId));
        category.setCategoryId(categoryId);
        category.setUuid(uuid);
        category.setSlug(GenerateSlugWithName.generateSlug(categoryCreateRequest.categoryName()));
        category.setIsDeleted(false);
        categoryRepository.save(category);
        return categoryMapper.fromCategory(category);
    }
    @Override
    public List<CategoryResponse> getAllCategories() {
        List<Category> categoryList = categoryRepository.findAllByIsDeletedFalse();
        if (categoryList.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Category found");
        }
        return categoryList.stream().map(categoryMapper::fromCategory).collect(Collectors.toList());
    }

    @Override
    public CategoryResponse  getCategoryByUuid(String uuid) {
        if (!categoryRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category " + uuid + " not found");
        }
        Category category = categoryRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, " Category " + uuid + " not found"));
        return categoryMapper.fromCategory(category);
    }

    @Override
    public CategoryResponse getCategoryByCategoryName(String brandName) {
        if (!categoryRepository.existsByCategoryNameIgnoreCaseAndIsDeletedFalse(brandName)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category " + brandName + " not found");
        }
        Category category = categoryRepository.findByCategoryNameIgnoreCaseAndIsDeletedFalse(brandName).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category" + brandName + " not found"));
        return categoryMapper.fromCategory(category);
    }

    @Override
    public void deleteCategoryByUuid(String uuid) {
        if (!categoryRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This category does not have in the system");
        }
        Category category = categoryRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, " Category " + uuid + " not found"));
        category.setIsDeleted(true);
        categoryRepository.save(category);
    }

    @Override
    public CategoryResponse  updateCategoryByUuid(String uuid, UpdateCategoryRequest updateCategoryRequest) {
        if (!categoryRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + uuid + " not found");
        }
        Category category = categoryRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, " Category " + uuid + " not found"));
        categoryMapper.updateCategory(updateCategoryRequest, category);
        category.setSlug(GenerateSlugWithName.generateSlug(updateCategoryRequest.categoryName()));
        categoryRepository.save(category);
        return categoryMapper.fromCategory(category);
    }

    @Override
    public List<CategoryResponse > searchCategoryBySlug(String slug) {
        List<Category> categoryList = categoryRepository.findByCategoryNameContainingIgnoreCaseAndIsDeletedFalse(slug);
        return categoryList.stream().map(categoryMapper::fromCategory).collect(Collectors.toList());
    }
}
