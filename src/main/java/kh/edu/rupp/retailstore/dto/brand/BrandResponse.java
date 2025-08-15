package kh.edu.rupp.retailstore.dto.brand;

public record BrandResponse(
        Integer brandId,
        String uuid,
        String brandName,
        String slug
) {
}
