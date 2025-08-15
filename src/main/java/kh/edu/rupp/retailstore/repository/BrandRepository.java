package kh.edu.rupp.retailstore.repository;


import kh.edu.rupp.retailstore.domain.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    boolean existsByBrandNameIgnoreCaseAndIsDeletedFalse(String name);
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    boolean existsByBrandIdAndIsDeletedFalse(int brandId);
    Brand findByBrandIdAndIsDeletedFalse(int brandId);
    Optional<Brand> findByBrandNameIgnoreCaseAndIsDeletedFalse(String brandName);
    List<Brand> findAllByIsDeletedFalse();
    Optional<Brand> findByUuidAndIsDeletedFalse(String uuid);
    List<Brand> findByBrandNameContainingIgnoreCaseAndIsDeletedFalse(String brandName);

}
