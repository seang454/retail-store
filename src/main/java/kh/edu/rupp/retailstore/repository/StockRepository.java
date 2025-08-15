package kh.edu.rupp.retailstore.repository;

import kh.edu.rupp.retailstore.domain.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, Integer> {
    Stock findByProduct_ProductIdAndIsDeletedFalse(Integer productId);
}
