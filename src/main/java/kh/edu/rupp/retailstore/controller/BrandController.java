package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.brand.BrandCreateRequest;
import kh.edu.rupp.retailstore.dto.brand.BrandResponse;
import kh.edu.rupp.retailstore.dto.brand.BrandUpdateRequest;
import kh.edu.rupp.retailstore.service.serviceInterface.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/brands")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public BrandResponse insertNewBrand(@RequestBody BrandCreateRequest brandCreateRequest){
        return brandService.insertNewBrand(brandCreateRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<BrandResponse> getAllBrands(){
        return brandService.getAllBrands();
    }

    @GetMapping("/{uuid}")
    public BrandResponse getBrandByUuid(@PathVariable String uuid){
        return brandService.getBrandByUuid(uuid);
    }

    @GetMapping("/name/{brandName}")
    public BrandResponse getBrandByBrandName(@PathVariable String brandName){
        return brandService.getBrandByBrandName(brandName);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @DeleteMapping("/{uuid}")
    public ResponseEntity<?> deleteBrandByUuid(@PathVariable String uuid){
        brandService.deleteBrandByUuid(uuid);
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NO_CONTENT.value());
        response.put("message", "Brand deleted successfully");
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

    @PatchMapping("/{uuid}")
    public BrandResponse updateBranchByUuid(@PathVariable String uuid,@RequestBody BrandUpdateRequest brandUpdateRequest){
        return brandService.updateBranchByUuid(uuid, brandUpdateRequest);
    }

    @GetMapping("/slug")
    public List<BrandResponse> searchBrandBySlug(@RequestParam String slug){
        return brandService.searchBrandBySlug(slug);
    }

}
