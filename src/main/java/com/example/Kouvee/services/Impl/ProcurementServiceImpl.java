package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementRequest;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.utils.Scheme;
import com.example.Kouvee.repositories.DetailProcurementRepository;
import com.example.Kouvee.repositories.ProcurementRepository;
import com.example.Kouvee.repositories.SchemeRepository;
import com.example.Kouvee.services.ProcurementService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class ProcurementServiceImpl implements ProcurementService {
    @Autowired
    ProcurementRepository procurementRepository;
    @Autowired
    DetailProcurementRepository detailProcurementRepository;

    @Autowired
    SupplierServiceImpl supplierService;

    @Autowired
    SchemeServiceImpl schemeService;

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
//                .withMatcher("noPO", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("supplier.name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())

                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }
    public void updateUndoneProcurementPrice(){
    }

    @Override
    @Transactional
    public Procurement confirm(Long id) {
        Procurement procurement = find(id);
        if (procurement.getNoPO() != null){
            return  null;
        }
        procurement.setConfirmationDate(new Date());
        procurement.setNoPO(generatePO());
        confirmDetail(procurement);
        return procurement;
    }

    @Override
    @Transactional
    public Procurement setDone(Long id) {
        Procurement procurement = find(id);
        if (procurement.getDone() || procurement.getNoPO() == null){
            return  null;
        }
        procurement.setDone(true);
        procurementDetailDone(procurement);
        return procurement;
    }

    private void procurementDetailDone(Procurement procurement){
        procurement.getDetailProcurementList().stream().forEach(detailProcurement -> {
            detailProcurement.getProduct().setStock(detailProcurement.getProduct().getStock() + detailProcurement.getTotalItem());
        });

    }

    private void confirmDetail(Procurement procurement){
        procurement.setTotal(0.0);
        procurement.setTotalProduct(0L);
        procurement.getDetailProcurementList().stream().map(detailProcurement -> {
            detailProcurement.setPriceAtTime(detailProcurement.getProduct().getPrice());
            return detailProcurement;
        }).forEach(detailProcurement -> {
            procurement.setTotalProduct(procurement.getTotalProduct() + 1);
            procurement.setTotal(procurement.getTotal() + (detailProcurement.getPriceAtTime()*detailProcurement.getTotalItem()));
        });
    }
    private String generatePO(){
        Scheme scheme = schemeService.get();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"));
        String dateFormatted = simpleDateFormat.format(calendar.getTime());

        String po = String.format("%s-%s-%02d", "PO", dateFormatted, scheme.getPO_Increment());
        scheme.setPO_Increment(scheme.getPO_Increment() + 1);

        return po;
    }
}
