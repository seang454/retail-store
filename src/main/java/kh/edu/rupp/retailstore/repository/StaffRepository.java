package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@ResponseStatus
public interface StaffRepository extends JpaRepository<Staff,Long> {
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    boolean existsByStaffIdAndIsDeletedFalse(int id);
    boolean existsByStoreStoreIdAndIsDeletedFalse(int storeId);
    boolean existsByManagerIdAndIsDeletedFalse(int managerId);
    boolean existsByUserIdAndIsDeletedFalse(int userId);
    List<Staff> findAllByIsDeletedFalse();
    Staff findByUuidAndIsDeletedFalse(String uuid);
}
