package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreRepository extends JpaRepository<Store, Integer> {
    boolean existsByStoreIdAndIsDeletedIsFalse(Integer storeId);
    boolean existsByPhoneAndIsDeletedFalse(String phoneNumber);
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    Optional<Store> findByStoreIdAndIsDeletedIsFalse(Integer storeId);
    Optional<Store> findByUuidAndIsDeletedIsFalse(String uuid);
    List<Store> findAllByIsDeletedIsFalse();
    List<Store> findBySlugContainingAndIsDeletedIsFalse(String slug);

}
