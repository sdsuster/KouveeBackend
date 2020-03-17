package com.example.Kouvee.repositories;

import com.example.Kouvee.models.cart.ProductCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCartRepository extends JpaRepository<ProductCart, Long> {
}
