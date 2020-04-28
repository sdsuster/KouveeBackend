package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.repositories.AnimalRepository;
import com.example.Kouvee.services.AnimalService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class AnimalServiceImpl implements AnimalService {
    @Autowired
    AnimalRepository animalRepository;

    @Autowired
    AnimalTypeServiceImpl animalTypeService;

    @Autowired
    AnimalSizeServiceImpl animalSizeService;

    @Autowired
    UserServiceImpl userService;

    public static final String NOT_FOUND_MSG = "Hewan tidak ditemukan!";

    @Override
    @SneakyThrows
    public Animal find(Long id) {
        return Optional.ofNullable(animalRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
    }

    @Override
    @SneakyThrows
    public Animal delete(Long id) {
        Animal animal = Optional.ofNullable(animalRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
        animal.setDeletedAt(new Date());
        return animalRepository.save(animal);
    }

    @Override
    public Animal store(AnimalRequest obj) {
        Animal animal = Animal.builder()
                .size(animalSizeService.find(obj.getSize()))
                .type(animalTypeService.find(obj.getType()))
                .build();
        animal.setBirthDate(obj.getBirthDate());
        animal.setName(obj.getName());
        try{
            User user = userService.find(obj.getUser());
            animal.setUser(user);
        }catch (Exception ignored){

        }

        return animalRepository.save(animal);
    }

    @Override
    @SneakyThrows
    public Animal update(Long id, AnimalRequest obj) {
        Animal animal = Optional.ofNullable(animalRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        animal.setBirthDate(obj.getBirthDate());
        animal.setName(obj.getName());

        if(obj.getSize() != null){
            animal.setSize(animalSizeService.find(obj.getSize()));
        }
        if(obj.getType() != null){
            animal.setType(animalTypeService.find(obj.getType()));
        }

        return animalRepository.save(animal);
    }

    public Animal store(AnimalRequest obj, User user) {
        Animal animal = Animal.builder()
                .size(animalSizeService.find(obj.getSize()))
                .type(animalTypeService.find(obj.getType()))
                .build();
        animal.setUser(user);
        animal.setBirthDate(obj.getBirthDate());
        animal.setName(obj.getName());

        return animalRepository.save(animal);
    }

    @SneakyThrows
    public Animal update(Long id, AnimalRequest obj, User user) {
        Animal animal = Optional.ofNullable(animalRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        animal.setBirthDate(obj.getBirthDate());
        animal.setUser(user);
        animal.setName(obj.getName());

        if(obj.getSize() != null){
            animal.setSize(animalSizeService.find(obj.getSize()));
        }
        if(obj.getType() != null){
            animal.setType(animalTypeService.find(obj.getType()));
        }

        return animalRepository.save(animal);
    }

    public List<Animal> all(User user) {
        return animalRepository.findByDeletedAtIsNullAndUserId(user.getId());
    }
    @Override
    public List<Animal> all() {
        return animalRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<Animal> searchByKeyword(String keyword) {
        List<Animal> animals = new ArrayList<>();

        ExampleMatcher nameMatcher = getMatcher();

        Animal animalExample = Animal.builder().build();
        animalExample.setName(keyword);

        Example<Animal> animalExample1 = Example.of(animalExample, nameMatcher);
        animalRepository.findAll(animalExample1).stream().filter(animal -> animal.getDeletedAt() == null).
                forEach(animals::add);
        return animals;
    }
    public List<Animal> searchByKeyword(String keyword, User user) {
        List<Animal> animals = new ArrayList<>();

        ExampleMatcher nameMatcher = getMatcher2();

        Animal animalExample = Animal.builder().user(user).build();
        animalExample.setName(keyword);

        Example<Animal> animalExample1 = Example.of(animalExample, nameMatcher);
        animalRepository.findAll(animalExample1).stream().filter(animal -> animal.getDeletedAt() == null).
                forEach(animals::add);
        return animals;
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matchingAny()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
    }
    private ExampleMatcher getMatcher2() {
        return ExampleMatcher.matching()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("user.id", ExampleMatcher.GenericPropertyMatchers.exact());
    }


    @Override
    public Page<Animal> pagination(Pageable pageable, String keyword) {
        if(keyword ==null || keyword == "")
            return animalRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Animal animalExample = Animal.builder().build();
            animalExample.setName(keyword);

            Example<Animal> animalExample1 = Example.of(animalExample, nameMatcher);

            return animalRepository.findAll(animalExample1, pageable);
        }
    }
    public Page<Animal> pagination(Pageable pageable, String keyword, User user) {
        if(keyword ==null)
            return animalRepository.findByDeletedAtIsNullAndUserId(user.getId(), pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher2();
            Animal animalExample = Animal.builder().user(user).build();
            animalExample.setName(keyword);

            Example<Animal> animalExample1 = Example.of(animalExample, nameMatcher);

            return animalRepository.findAll(animalExample1, pageable);
        }
    }

    @Override
    public Stream<Animal> delete(List<Long> ids) {

        return animalRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(animalSize -> {
            animalSize.setDeletedAt( new Date());
            animalRepository.save(animalSize);
            return Stream.of(animalSize);
        });
    }
}
