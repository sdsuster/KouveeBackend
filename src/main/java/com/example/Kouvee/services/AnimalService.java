package com.example.Kouvee.services;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.animal.AnimalResponse;

import java.util.List;
import java.util.stream.Stream;

public interface AnimalService extends BaseService<AnimalRequest, Animal> {
    Stream<Animal> delete(List<Long> ids);
}
