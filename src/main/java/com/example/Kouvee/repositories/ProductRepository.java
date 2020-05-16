package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product.Product;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.stream.Stream;

public interface ProductRepository extends SoftDeleteRepository<Product, Long> {
    List<Product> findBySupplierIdAndDeletedAtIsNullOrderByName(Long supplier_id);
    List<Product> findTop6ByDeletedAtIsNullOrderByTotalSoldDesc();
    @Query(value = "SELECT p from Product p WHERE (p.name like CONCAT('%',:keyword,'%') or p.supplier.name like CONCAT('%',:keyword,'%')) and p.stock < p.minimum and p.deletedAt is null")
    Page<Product> findAllBelowMinimum(String keyword, Pageable pageable);
}
