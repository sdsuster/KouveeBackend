package com.example.Kouvee.models.procurement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcurementRequest{

    long supplier;

    String noPO;

    private List<Long> detailProcurementList;

}
