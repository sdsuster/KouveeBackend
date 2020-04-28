package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeRequest;
import com.example.Kouvee.repositories.AnimalTypeRepository;
import com.example.Kouvee.services.AnimalTypeService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class AnimalTypeServiceImpl implements AnimalTypeService {
    @Autowired
    AnimalTypeRepository animalTypeRepository;

    @Override
    @SneakyThrows
    public AnimalType find(Long id) {
        return Optional.ofNullable(animalTypeRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Tipe hewan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public AnimalType delete(Long id) {
        AnimalType animalType = Optional.ofNullable(animalTypeRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(animalType == null){

            throw new NotFoundException("Tipe hewan tidak ditemukan!");
        }else {
            animalType.setDeletedAt(new Date());
        }
        return animalTypeRepository.save(animalType);
    }

    @Override
    @SneakyThrows
    public AnimalType store(AnimalTypeRequest obj) {
        AnimalType animalType = AnimalType.builder().name(obj.getName()).build();
        AnimalType animalType1F = animalTypeRepository.findFirstByNameAndDeletedAtIsNull(obj.getName());
        if(animalType1F != null){
            throw new NotFoundException("Jenis Hewan harus unik");
        }
        return animalTypeRepository.save(animalType);
    }

    @Override
    @SneakyThrows
    public AnimalType update(Long id, AnimalTypeRequest obj) {
        AnimalType animalType = Optional.ofNullable(animalTypeRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(animalType == null){

            throw new NotFoundException("Tipe hewan tidak ditemukan!");
        }else {
            animalType.setName(obj.getName());
        }
        return animalTypeRepository.save(animalType);
    }

    @Override
    public List<AnimalType> all() {
        return animalTypeRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<AnimalType> searchByKeyword(String keyword) {
        List<AnimalType> animalTypeResponses = new ArrayList<>();

        ExampleMatcher nameMatcher = getMatcher();
        Example<AnimalType> animalTypeExample = getExample(keyword, nameMatcher);
        animalTypeRepository.findAll(animalTypeExample).stream().filter(animalType -> animalType.getDeletedAt() == null).
                forEach(animalTypeResponses::add);
        return animalTypeResponses;
    }

    private Example<AnimalType> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(AnimalType.builder().name(keyword).build(), nameMatcher);
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matchingAll()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }

    @Override
    public Page<AnimalType> pagination(Pageable pageable, String keyword) {
        if(keyword ==null || keyword == "")
            return animalTypeRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Example<AnimalType> animalSizeExample = getExample(keyword, nameMatcher);

            return animalTypeRepository.findAll(animalSizeExample, pageable);
        }
    }

    @Override
    public Stream<AnimalType> delete(List<Long> ids) {
        return animalTypeRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(animalSize -> {
            animalSize.setDeletedAt( new Date());
            animalTypeRepository.save(animalSize);
            return Stream.of(animalSize);
        });
    }
}
