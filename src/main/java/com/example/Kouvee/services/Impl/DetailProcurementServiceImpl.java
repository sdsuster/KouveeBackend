package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_producrement.DetailProcurementResponse;
import com.example.Kouvee.services.DetailProcurementService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class DetailProcurementServiceImpl implements DetailProcurementService {
    @Override
    public DetailProcurementResponse find(Long id) {
        return null;
    }

    @Override
    public DetailProcurementResponse delete(Long id) {
        return null;
    }

    @Override
    public DetailProcurementResponse store(DetailProcurement obj) {
        return null;
    }

    @Override
    public DetailProcurementResponse update(Long id, DetailProcurement obj) {
        return null;
    }

    @Override
    public List<DetailProcurementResponse> all() {
        return null;
    }

    @Override
    public List<DetailProcurementResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<DetailProcurementResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
