package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_producrement.DetailProcurementRequest;
import com.example.Kouvee.repositories.DetailProcurementRepository;
import com.example.Kouvee.services.DetailProcurementService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DetailProcurementServiceImpl implements DetailProcurementService {
    @Autowired
    DetailProcurementRepository detailProcurementRepository;

    @Autowired
    ProcurementServiceImpl procurementService;

    @Autowired
    ProductServiceImpl productService;

    @Override
    @SneakyThrows
    public DetailProcurement find(Long id) {
        return Optional.ofNullable(detailProcurementRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Detail pengadaan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public DetailProcurement delete(Long id) {
        DetailProcurement detailProcurement = Optional.ofNullable(detailProcurementRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(detailProcurement == null){

            throw new NotFoundException("Detail pengadaan tidak ditemukan!");
        }else {
            detailProcurement.setDeletedAt(new Date());
        }
        detailProcurementRepository.deleteById(id);
        return detailProcurement;
    }

    @Override
    public DetailProcurement store(DetailProcurementRequest obj) {
        DetailProcurement detailProcurement = detailProcurementRepository.findByProductIdAndProcurementId(obj.getProduct(), obj.getProcurement());

        if(detailProcurement != null){
            detailProcurement.setTotalItem(detailProcurement.getTotalItem() + obj.getTotalItem());
        }else{
            detailProcurement = DetailProcurement.builder()
                    .procurement(procurementService.find(obj.getProcurement()))
                    .product(productService.find(obj.getProduct()))
                    .totalItem(obj.getTotalItem())
                    .build();
        }
        return detailProcurementRepository.save(detailProcurement);
    }

    @Override
    @SneakyThrows
    public DetailProcurement update(Long id, DetailProcurementRequest obj) {
        DetailProcurement detailProcurement = find(id);
        detailProcurement.setTotalItem(obj.getTotalItem());
        return detailProcurementRepository.save(detailProcurement);
    }

    @Override
    public List<DetailProcurement> all() {
        return null;
    }

    @Override
    public List<DetailProcurement> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<DetailProcurement> pagination(Pageable pageable, String keyword) {
        return null;
    }

    @Override
    @Transactional
    public Boolean deleteAll(Long idProcurement) {
        detailProcurementRepository.deleteAll(detailProcurementRepository.findByProcurementId(idProcurement).collect(Collectors.toList()));

        return true;
    }
}
