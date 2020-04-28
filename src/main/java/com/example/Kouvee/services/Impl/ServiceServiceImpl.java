package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service.ServiceRequest;
import com.example.Kouvee.repositories.ServiceRepository;
import com.example.Kouvee.services.ServiceService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@org.springframework.stereotype.Service
public class ServiceServiceImpl implements ServiceService {

    @Autowired
    ServiceRepository serviceRepository;


    public static final String NOT_FOUND_MSG = "Layanan tidak ditemukan!";

    @Override
    @SneakyThrows
    public Service find(Long id) {
        return Optional.ofNullable(serviceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
    }

    @Override
    @SneakyThrows
    public Service delete(Long id) {
        Service product = Optional.ofNullable(serviceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
        product.setDeletedAt(new Date());
        return serviceRepository.save(product);
    }

    @Override
    public Service store(ServiceRequest obj) {
        Service service = Service.builder()
                .totalSold(0)
                .name(obj.getName())
                .build();
        return serviceRepository.save(service);
    }

    @Override
    @SneakyThrows
    public Service update(Long id, ServiceRequest obj) {
        Service service = Optional.ofNullable(serviceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        service.setName(obj.getName());

        return serviceRepository.save(service);
    }

    @Override
    public List<Service> all() {
        return serviceRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<Service> searchByKeyword(String keyword) {
        List<Service> services = new ArrayList<>();

        ExampleMatcher nameMatcher = getMatcher();

        Example<Service> serviceExample = getExample(keyword, nameMatcher);

        if(keyword != null){
            serviceRepository.findAll(serviceExample).stream().filter(service -> service.getDeletedAt() == null && service.getName().toLowerCase().contains(keyword)).
                    forEach(services::add);
        }else {
            serviceRepository.findAll().stream().filter(service -> service.getDeletedAt() == null).
                    forEach(services::add);
        }

        return services;
    }

    private Example<Service> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(Service.builder().name(keyword).build(), nameMatcher);
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matching()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }

    @Override
    public Page<Service> pagination(Pageable pageable, String keyword) {
        if(keyword ==null)
            return serviceRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Example<Service> animalSizeExample = getExample(keyword, nameMatcher);

            return serviceRepository.findAll(animalSizeExample, pageable);
        }
    }
    @Override
    public Stream<Service> delete(List<Long> ids) {
        return serviceRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(service -> {
            service.setDeletedAt( new Date());
            serviceRepository.save(service);
            return Stream.of(service);
        });
    }
}
