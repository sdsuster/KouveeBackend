package com.example.Kouvee.repositories;

import com.example.Kouvee.models.cart.DetailProductCart;
import com.example.Kouvee.models.cart.DetailServiceCart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailServiceCartRepository extends JpaRepository<DetailServiceCart, Long> {
}
