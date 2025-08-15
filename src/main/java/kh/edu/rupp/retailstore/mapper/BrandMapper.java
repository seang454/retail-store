package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.Brand;
import kh.edu.rupp.retailstore.dto.brand.BrandCreateRequest;
import kh.edu.rupp.retailstore.dto.brand.BrandResponse;
import kh.edu.rupp.retailstore.dto.brand.BrandUpdateRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper (componentModel = "spring")
public interface BrandMapper {
    BrandResponse fromBrand(Brand brand);
    Brand toBrand(BrandCreateRequest brandCreateRequest);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateBrand(BrandUpdateRequest brandUpdateRequest, @MappingTarget Brand brand);
}
