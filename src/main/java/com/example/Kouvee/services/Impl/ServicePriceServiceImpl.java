package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceRequest;
import com.example.Kouvee.repositories.ServicePriceRepository;
import com.example.Kouvee.services.ServicePriceService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ServicePriceServiceImpl implements ServicePriceService {
    @Autowired
    ServicePriceRepository servicePriceRepository;

    @Autowired
    AnimalTypeServiceImpl animalTypeService;

    @Autowired
    AnimalSizeServiceImpl animalSizeService;
    @Autowired
    AnimalServiceImpl animalService;


    @Autowired
    ServiceServiceImpl serviceService;

    public static final String NOT_FOUND_MSG = "Harga layanan tidak ditemukan!";

    @Override
    @SneakyThrows
    public ServicePrice find(Long id) {
        return Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
    }

    @Override
    @SneakyThrows
    public ServicePrice delete(Long id) {
        ServicePrice servicePrice = Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
        servicePrice.setDeletedAt(new Date());
        return servicePriceRepository.save(servicePrice);
    }

    @Override
    public ServicePrice store(ServicePriceRequest obj) {
        ServicePrice servicePrice = ServicePrice.builder()
                .price(obj.getPrice())
                .size(animalSizeService.find(obj.getSize()))
                .type(animalTypeService.find(obj.getType()))
                .service(serviceService.find(obj.getService()))
                .build();
        return servicePriceRepository.save(servicePrice);
    }

    @Override
    @SneakyThrows
    public ServicePrice update(Long id, ServicePriceRequest obj) {
        ServicePrice servicePrice = Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        servicePrice.setPrice(obj.getPrice());
        if(obj.getService() != null){
            servicePrice.setService(serviceService.find(obj.getService()));
        }
        if(obj.getSize() != null){
            servicePrice.setSize(animalSizeService.find(obj.getSize()));
        }
        if(obj.getType() != null){
            servicePrice.setType(animalTypeService.find(obj.getType()));
        }

        return servicePriceRepository.save(servicePrice);
    }

    @Override
    public List<ServicePrice> all() {
        throw new NotYetImplementedException();
        //return productRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<ServicePrice> searchByKeyword(String keyword) {
        throw new NotYetImplementedException();
    }


    private Example<ServicePrice> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(ServicePrice.builder()
                            .service(com.example.Kouvee.models.service.Service.builder().name(keyword).build())
                            .type(AnimalType.builder().name(keyword).build())
                            .size(AnimalSize.builder().name(keyword).build()).build(), nameMatcher);
    }
    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matching()
                .withMatcher("service.name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact())
                .withMatcher("type.deletedAt", ExampleMatcher.GenericPropertyMatchers.exact())
                .withMatcher("size.deletedAt", ExampleMatcher.GenericPropertyMatchers.exact())
                .withMatcher("service.deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }

    @Override
    public Page<ServicePrice> pagination(Pageable pageable, String keyword) {
        return servicePriceRepository.findByDeletedAtIsNullAndTypeDeletedAtNullAndSizeDeletedAtNullAndServiceDeletedAtNull(pageable);
    }
    @Override
    @Transactional
    public Page<ServicePrice> pagination(Pageable pageable, Long animalId, String keyword) {
        Animal animal = animalService.find(animalId);
        String bufKey = keyword == null? "":keyword;
        return servicePriceRepository.findAllByServiceNameContainsAndTypeIdAndSizeIdAndDeletedAtNullAndTypeDeletedAtNullAndSizeDeletedAtNullAndServiceDeletedAtNull(bufKey,
                animal.getType().getId(),
                animal.getSize().getId(),
                pageable);
    }
    @Override
    public Stream<ServicePrice> delete(List<Long> ids) {
        return servicePriceRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(servicePrice -> {
            servicePrice.setDeletedAt( new Date());
            servicePriceRepository.save(servicePrice);
            return Stream.of(servicePrice);
        });
    }
    public Stream<AnimalType> getAvailableAnimalType(Long id){
        List<AnimalSize> animalSizes = animalSizeService.all();
        List<AnimalType> animalTypes = animalTypeService.all();
        long animalSizesCount = animalSizes.size();


        return animalTypes.stream().filter(animalType -> servicePriceRepository
                        .countByServiceIdAndTypeIdAndDeletedAtNull(id, animalType.getId())<animalSizesCount);
    }
    @Transactional
    public Stream<AnimalSize> getAvailableAnimalSize(Long s_id, Long t_id){

        List<ServicePrice> ser = servicePriceRepository.findAllByServiceIdAndTypeIdAndDeletedAtNull(s_id, t_id).collect(Collectors.toList());

        return animalSizeService.all().stream().filter(animalSize -> {
            for (ServicePrice sp:
                 ser) {
                if (sp.getSize().getId() == animalSize.getId())
                    return  false;
            }
            return true;
        });
    }

}
