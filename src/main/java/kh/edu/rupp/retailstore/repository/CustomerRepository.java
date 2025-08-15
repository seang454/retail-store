package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByUuidAndIsDeletedFalse(String uuid);
    boolean existsByCustomerIdAndIsDeletedFalse(int id);
    List<Customer> findAllByIsDeletedFalse();
    List<Customer> findBySlugContainingAndIsDeletedFalse(String slug);
    Optional<Customer> findByUuidAndIsDeletedFalse(String uuid);
}
