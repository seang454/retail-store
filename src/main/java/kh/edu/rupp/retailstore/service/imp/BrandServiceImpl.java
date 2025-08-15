package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Brand;
import kh.edu.rupp.retailstore.dto.brand.BrandCreateRequest;
import kh.edu.rupp.retailstore.dto.brand.BrandResponse;
import kh.edu.rupp.retailstore.dto.brand.BrandUpdateRequest;
import kh.edu.rupp.retailstore.mapper.BrandMapper;
import kh.edu.rupp.retailstore.repository.BrandRepository;
import kh.edu.rupp.retailstore.service.serviceInterface.BrandService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;
    @Override
    public BrandResponse insertNewBrand(BrandCreateRequest brandCreateRequest) {
        log.info("Insert new brand",brandCreateRequest.brandName());
        if (brandRepository.existsByBrandNameIgnoreCaseAndIsDeletedFalse(brandCreateRequest.brandName())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Brand " + brandCreateRequest.brandName() + " already exists");
        }
        Brand brand = brandMapper.toBrand(brandCreateRequest);
        String uuid;
        do {
            uuid = UUID.randomUUID().toString();
        }while (brandRepository.existsByUuidAndIsDeletedFalse(uuid));
        if (uuid==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "System have a bit error to generate brand to System. Please try again!");
        }
        int brandId;
        do {
            brandId = new Random().nextInt(10000);
        }while (brandRepository.existsByBrandIdAndIsDeletedFalse(brandId));
        brand.setBrandId(brandId);
        brand.setUuid(uuid);
        brand.setSlug(GenerateSlugWithName.generateSlug(brandCreateRequest.brandName()));
        brand.setIsDeleted(false);
        brandRepository.save(brand);
        return brandMapper.fromBrand(brand);
    }
    @Override
    public List<BrandResponse> getAllBrands() {
        List<Brand> brandList = brandRepository.findAllByIsDeletedFalse();
        if (brandList.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Brands found");
        }
        return brandList.stream().map(brandMapper::fromBrand).collect(Collectors.toList());
    }

    @Override
    public BrandResponse getBrandByUuid(String uuid) {
        if (!brandRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + uuid + " not found");
        }
        Brand brand = brandRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + uuid + " not found"));
        return brandMapper.fromBrand(brand);
    }

    @Override
    public BrandResponse getBrandByBrandName(String brandName) {
        if (!brandRepository.existsByBrandNameIgnoreCaseAndIsDeletedFalse(brandName)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + brandName + " not found");
        }
        Brand brand = brandRepository.findByBrandNameIgnoreCaseAndIsDeletedFalse(brandName).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + brandName + " not found"));
        return brandMapper.fromBrand(brand);
    }

    @Override
    public void deleteBrandByUuid(String uuid) {
        if (!brandRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This user does not have in the system");
        }
        Brand brand  = brandRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST, "This user does not have in the system"));
        brand.setIsDeleted(true);
        brandRepository.save(brand);
    }

    @Override
    public BrandResponse updateBranchByUuid(String uuid, BrandUpdateRequest brandUpdateRequest) {
        if (!brandRepository.existsByUuidAndIsDeletedFalse(uuid)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + uuid + " not found");
        }
        Brand brand = brandRepository.findByUuidAndIsDeletedFalse(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand " + uuid + " not found"));
        brandMapper.updateBrand(brandUpdateRequest, brand);
        brand.setSlug(GenerateSlugWithName.generateSlug(brandUpdateRequest.brandName()));
        brandRepository.save(brand);
        return brandMapper.fromBrand(brand);
    }

    @Override
    public List<BrandResponse> searchBrandBySlug(String slug) {
        List<Brand> brand = brandRepository.findByBrandNameContainingIgnoreCaseAndIsDeletedFalse(slug);
        return brand.stream().map(brandMapper::fromBrand).collect(Collectors.toList());
    }
}
