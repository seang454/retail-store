package kh.edu.rupp.retailstore.dto.category;

public record CategoryResponse(
        Integer categoryId,
        String uuid,
        String categoryName,
        String slug

) {
}
