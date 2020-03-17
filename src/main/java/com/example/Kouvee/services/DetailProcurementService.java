package com.example.Kouvee.services;

import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_producrement.DetailProcurementRequest;
import com.example.Kouvee.models.detail_producrement.DetailProcurementResponse;

public interface DetailProcurementService extends BaseService<DetailProcurementRequest, DetailProcurement> {
    Boolean deleteAll(Long idProcurement);
}
