package com.example.Kouvee.repositories;

import com.example.Kouvee.models.animal_type.AnimalType;

public interface AnimalTypeRepository extends SoftDeleteRepository<AnimalType, Long> {
    public AnimalType findFirstByNameAndDeletedAtIsNull(String name);
}
