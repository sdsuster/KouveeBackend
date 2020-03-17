package com.example.Kouvee.services;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BaseService<T, S> {
    S find(Long id);
    S delete(Long id);
    S store(T obj);
    S update(Long id, T obj);
    List<S> all();
    List<S> searchByKeyword(String keyword);
    Page<S> pagination(Pageable pageable, String keyword);
}
