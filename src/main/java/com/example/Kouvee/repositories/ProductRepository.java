package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product.Product;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Stream;

public interface ProductRepository extends SoftDeleteRepository<Product, Long> {
    List<Product> findBySupplierIdAndDeletedAtIsNullOrderByName(Long supplier_id);
}
