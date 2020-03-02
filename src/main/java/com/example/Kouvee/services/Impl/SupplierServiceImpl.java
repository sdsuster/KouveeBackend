package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.supplier.SupplierConstant;
import com.example.Kouvee.models.supplier.SupplierRequest;
import com.example.Kouvee.repositories.SupplierRepository;
import com.example.Kouvee.services.SupplierService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {
    @Autowired
    SupplierRepository supplierRepository;

    @Override
    @SneakyThrows
    public Supplier find(Long id) {
        return Optional.ofNullable(supplierRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Supplier tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public Supplier delete(Long id) {
        Supplier supplier = Optional.ofNullable(supplierRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(supplier == null){

            throw new NotFoundException("Supplier tidak ditemukan!");
        }else {
            supplier.setDeletedAt(new Date());
        }
        return supplierRepository.save(supplier);
    }

    @Override
    public Supplier store(SupplierRequest obj) {
        Supplier supplier = Supplier.builder().name(obj.getName()).address(obj.getName()).telephone(obj.getTelephone())
                .build();
        return supplierRepository.save(supplier);
    }

    @Override
    @SneakyThrows
    public Supplier update(Long id, SupplierRequest obj) {
        Supplier supplier = Optional.ofNullable(supplierRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(supplier == null){

            throw new NotFoundException("Supplier tidak ditemukan!");
        }else {
            supplier.setName(obj.getName());
            supplier.setAddress(obj.getAddress());
            supplier.setTelephone(obj.getTelephone());
        }
        return supplierRepository.save(supplier);
    }

    @Override
    public List<Supplier> all() {
        return supplierRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<Supplier> searchByKeyword(String keyword) {
        List<Supplier> supplierResponses = new ArrayList<>();

        ExampleMatcher nameMatcher = ExampleMatcher.matchingAny()
                .withMatcher(SupplierConstant.NAME, ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher(SupplierConstant.ADDRESS, ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("telephone", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());

        Example<Supplier> supplierExample = Example.of(Supplier.builder().name(keyword).address(keyword).telephone(keyword)
                .build(), nameMatcher);

        supplierRepository.findAll(supplierExample).stream().filter(supplier -> supplier.getDeletedAt() == null).
                forEach(supplier ->  supplierResponses.add(supplier));

        return supplierResponses;
    }

    @Override
    public Page<Supplier> pagination(Pageable pageable, String keyword) {
        return supplierRepository.findByDeletedAtIsNull(pageable);
    }
}
