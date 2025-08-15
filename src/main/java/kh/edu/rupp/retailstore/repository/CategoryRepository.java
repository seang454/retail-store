package kh.edu.rupp.retailstore.repository;
import kh.edu.rupp.retailstore.domain.Category;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends CrudRepository<Category, Long> {
    boolean existsByCategoryNameIgnoreCaseAndIsDeletedFalse(String name);
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    boolean existsByCategoryIdAndIsDeletedFalse(int categoryId);
    Category findByCategoryIdAndIsDeletedFalse(int categoryId);
    Optional<Category> findByCategoryNameIgnoreCaseAndIsDeletedFalse(String brandName);
    List<Category> findAllByIsDeletedFalse();
    Optional<Category> findByUuidAndIsDeletedFalse(String uuid);
    List<Category> findByCategoryNameContainingIgnoreCaseAndIsDeletedFalse(String brandName);
}
