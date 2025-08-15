package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Brand;
import kh.edu.rupp.retailstore.domain.Category;
import kh.edu.rupp.retailstore.dto.category.CategoryCreateRequest;
import kh.edu.rupp.retailstore.dto.category.CategoryResponse;
import kh.edu.rupp.retailstore.dto.category.UpdateCategoryRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse fromCategory(Category category);
    Category toCategory(CategoryCreateRequest categoryCreateRequest);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateCategory(UpdateCategoryRequest updateCategoryRequest, @MappingTarget Category category);
}
