package com.example.Kouvee.models.procurement;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.supplier.Supplier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Procurement extends BaseEntity<ProcurementResponse> {

    @ManyToOne()
    Supplier supplier;

    @Column(name = ProcurementConstant.NO_PO)
    String noPO;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = ProcurementConstant.PRODUCREMENT_MAP_DETAIL)
    private List<DetailProcurement> detailProcurementList;

    @Override
    public ProcurementResponse toResponse() {
        return null;
    }
}
