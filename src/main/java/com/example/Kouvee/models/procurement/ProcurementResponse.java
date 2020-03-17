package com.example.Kouvee.models.procurement;

import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_producrement.DetailProcurementResponse;
import com.example.Kouvee.models.supplier.Supplier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProcurementResponse extends BaseResponse {
    Supplier supplier;

    String noPO;

    private List<DetailProcurementResponse> detailProcurementList;

    Long totalProduct = 0L;

    Double total = 0.0;
    Boolean done = false;
}
