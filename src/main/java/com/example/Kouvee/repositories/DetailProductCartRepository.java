package com.example.Kouvee.repositories;

import com.example.Kouvee.models.cart.DetailProductCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailProductCartRepository extends JpaRepository<DetailProductCart, Long> {
}
