package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeRequest;
import com.example.Kouvee.repositories.AnimalSizeRepository;
import com.example.Kouvee.services.AnimalSizeService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class AnimalSizeServiceImpl implements AnimalSizeService {
    @Autowired
    AnimalSizeRepository animalSizeRepository;

    @Override
    @SneakyThrows
    public AnimalSize find(Long id) {
        return Optional.ofNullable(animalSizeRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Ukuran hewan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public AnimalSize delete(Long id) {
        AnimalSize animalType = Optional.ofNullable(animalSizeRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(animalType == null){

            throw new NotFoundException("Ukuran hewan tidak ditemukan!");
        }else {
            animalType.setDeletedAt(new Date());
        }
        return animalSizeRepository.save(animalType);
    }

    @Override
    public AnimalSize store(AnimalSizeRequest obj) {
        AnimalSize animalSize = AnimalSize.builder().name(obj.getName()).build();
        return animalSizeRepository.save(animalSize);
    }

    @Override
    @SneakyThrows
    public AnimalSize update(Long id, AnimalSizeRequest obj) {
        AnimalSize animalSize = Optional.ofNullable(animalSizeRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(animalSize == null){

            throw new NotFoundException("Ukuran hewan tidak ditemukan!");
        }else {
            animalSize.setName(obj.getName());
        }
        return animalSizeRepository.save(animalSize);
    }

    @Override
    public List<AnimalSize> all() {
        List<AnimalSize> animalTypes = new ArrayList<>();
        List<AnimalSize> animalSizes = animalSizeRepository.findByDeletedAtIsNull();
        animalSizes.forEach(animalSize -> animalTypes.add(animalSize));
        return animalTypes;
    }

    @Override
    public List<AnimalSize> searchByKeyword(String keyword) {

        ExampleMatcher nameMatcher = getMatcher();
        Example<AnimalSize> animalSizeExample = getExample(keyword, nameMatcher);

        return animalSizeRepository.findAll(animalSizeExample);
    }

    private Example<AnimalSize> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(AnimalSize.builder().name(keyword).build(), nameMatcher);
    }

    @Override
    public Page<AnimalSize> pagination(Pageable pageable, String keyword) {
        if(keyword ==null || keyword == "")
            return animalSizeRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Example<AnimalSize> animalSizeExample = getExample(keyword, nameMatcher);

            return animalSizeRepository.findAll(animalSizeExample, pageable);
        }
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matchingAll()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
    }
    @Override
    public Stream<AnimalSize> delete(List<Long> ids) {

        return animalSizeRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(animalSize -> {
            animalSize.setDeletedAt( new Date());
            animalSizeRepository.save(animalSize);
            return Stream.of(animalSize);
        });
    }
}
