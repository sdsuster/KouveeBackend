package com.example.Kouvee.models.procurement;

import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.supplier.Supplier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import org.springframework.beans.BeanUtils;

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

    @Builder.Default
    @Column(name = ProcurementConstant.N_PRODUCT)
    Long totalProduct = 0L;

    @Builder.Default
    @Column(name = ProcurementConstant.TOTAL)
    Double total = 0.0;

    @Builder.Default
    @Column(name = ProcurementConstant.IS_DONE)
    Boolean done = false;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = ProcurementConstant.PRODUCREMENT_MAP_DETAIL)
    private List<DetailProcurement> detailProcurementList;

    @Override
    public ProcurementResponse toResponse() {
        ProcurementResponse procurement = new ProcurementResponse();
        BeanUtils.copyProperties(this, procurement, "detailProcurementList");

        return procurement;
    }
}
