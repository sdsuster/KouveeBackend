package com.example.Kouvee.services;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeRequest;

import java.util.List;
import java.util.stream.Stream;

public interface AnimalTypeService extends BaseService<AnimalTypeRequest, AnimalType> {
    Stream<AnimalType> delete(List<Long> ids);
}
