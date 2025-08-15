package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.category.CategoryCreateRequest;
import kh.edu.rupp.retailstore.dto.category.CategoryResponse;
import kh.edu.rupp.retailstore.dto.category.UpdateCategoryRequest;
import kh.edu.rupp.retailstore.service.serviceInterface.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoryResponse insertNewCategory(@RequestBody CategoryCreateRequest categoryCreateRequest){
        return categoryService.insertNewCategory(categoryCreateRequest);
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/{uuid}")
    public CategoryResponse getCategoryByUuid(@PathVariable String uuid){
        return categoryService.getCategoryByUuid(uuid);
    }

    @GetMapping("/name/{brandName}")
    public CategoryResponse getCategoryByCategoryName(@PathVariable String brandName){
        return categoryService.getCategoryByCategoryName(brandName);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{uuid}")
    public ResponseEntity<?> deleteCategoryByUuid(@PathVariable String uuid){
        categoryService.deleteCategoryByUuid(uuid);
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NO_CONTENT.value());
        response.put("message", "Brand deleted successfully");
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

    @PatchMapping("/{uuid}")
    public CategoryResponse updateCategoryByUuid(@PathVariable String uuid,@RequestBody UpdateCategoryRequest updateCategoryRequest){
        return categoryService.updateCategoryByUuid(uuid, updateCategoryRequest);
    }

    @GetMapping("/slug")
    public List<CategoryResponse> searchCategoryBySlug(@RequestParam String slug){
        return categoryService.searchCategoryBySlug(slug);
    }
}
