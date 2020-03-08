package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementRequest;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.repositories.DetailProcurementRepository;
import com.example.Kouvee.repositories.ProcurementRepository;
import com.example.Kouvee.services.ProcurementService;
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
public class ProcurementServiceImpl implements ProcurementService {
    @Autowired
    ProcurementRepository procurementRepository;
    @Autowired
    DetailProcurementRepository detailProcurementRepository;

    @Autowired
    SupplierServiceImpl supplierService;

    @Override
    @SneakyThrows
    public Procurement find(Long id) {
        return Optional.ofNullable(procurementRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Pengadaan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public Procurement delete(Long id) {
        Procurement procurement = Optional.ofNullable(procurementRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(procurement == null){

            throw new NotFoundException("Pengadaan tidak ditemukan!");
        }else {
            procurement.setDeletedAt(new Date());
        }
        return procurementRepository.save(procurement);
    }

    @Override
    public Procurement store(ProcurementRequest obj) {
        Procurement procurement = Procurement.builder().supplier(supplierService.find(obj.getSupplier())).build();
        return procurementRepository.save(procurement);
    }

    @Override
    @SneakyThrows
    public Procurement update(Long id, ProcurementRequest obj) {
//        Procurement procurement = Optional.ofNullable(procurementRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
//        if(procurement == null){
//
//            throw new NotFoundException("Pengadaan tidak ditemukan!");
//        }else {
//            procurement.setSupplier(supplierService.find(obj.getSupplier()));
//        }
//
//        return procurementRepository.save(procurement);
        return  null;
    }

    @Override
    public List<Procurement> all() {

        return procurementRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<Procurement> searchByKeyword(String keyword) {

        ExampleMatcher nameMatcher = getMatcher();
        Example<Procurement> animalSizeExample = getExample(keyword, nameMatcher);

        return procurementRepository.findAll(animalSizeExample);
    }

    private Example<Procurement> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(Procurement.builder().noPO(keyword).supplier(Supplier.builder().name(keyword).build()).build(), nameMatcher);
    }

    @Override
    public Page<Procurement> pagination(Pageable pageable, String keyword) {
        if(keyword ==null)
            return procurementRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Example<Procurement> animalSizeExample = getExample(keyword, nameMatcher);

            return procurementRepository.findAll(animalSizeExample, pageable);
        }
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matchingAny()
                .withMatcher("noPO", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("supplier", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
    }
    public void updateUndoneProcurementPrice(){
    }
}
