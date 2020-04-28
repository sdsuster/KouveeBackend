package com.example.Kouvee.repositories;

import com.example.Kouvee.models.animal.Animal;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AnimalRepository extends SoftDeleteRepository<Animal, Long> {
    List<Animal> findByDeletedAtIsNullAndUserId(Long id);
    Page<Animal> findByDeletedAtIsNullAndUserId(Long id, Pageable pageable);
}
