package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementResponse;
import com.example.Kouvee.services.ProcurementService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class ProcurementServiceImpl implements ProcurementService {
    @Override
    public ProcurementResponse find(Long id) {
        return null;
    }

    @Override
    public ProcurementResponse delete(Long id) {
        return null;
    }

    @Override
    public ProcurementResponse store(Procurement obj) {
        return null;
    }

    @Override
    public ProcurementResponse update(Long id, Procurement obj) {
        return null;
    }

    @Override
    public List<ProcurementResponse> all() {
        return null;
    }

    @Override
    public List<ProcurementResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<ProcurementResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
