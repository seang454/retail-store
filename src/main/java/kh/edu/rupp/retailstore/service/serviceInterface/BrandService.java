package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.brand.BrandCreateRequest;
import kh.edu.rupp.retailstore.dto.brand.BrandResponse;
import kh.edu.rupp.retailstore.dto.brand.BrandUpdateRequest;
import kh.edu.rupp.retailstore.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface BrandService {
    BrandResponse insertNewBrand(BrandCreateRequest brandCreateRequest);
    List<BrandResponse> getAllBrands();
    BrandResponse getBrandByUuid(String uuid);
    BrandResponse getBrandByBrandName(String brandName);
    void deleteBrandByUuid(String uuid);
    BrandResponse updateBranchByUuid(String uuid, BrandUpdateRequest brandUpdateRequest);
    List<BrandResponse> searchBrandBySlug(String slug);

}
