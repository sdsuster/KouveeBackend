package com.example.Kouvee.services;

import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementRequest;
import com.example.Kouvee.models.procurement.ProcurementResponse;

public interface ProcurementService extends BaseService<ProcurementRequest, Procurement> {
    Procurement confirm(Long id);
    Procurement setDone(Long id);
}
