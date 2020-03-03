package com.example.Kouvee.services;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeRequest;

import java.util.List;
import java.util.stream.Stream;

public interface AnimalSizeService extends BaseService<AnimalSizeRequest, AnimalSize> {
    Stream<AnimalSize> delete(List<Long> ids);
}
