package com.example.Kouvee.models.supplier;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.*;

@Builder
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponse extends BaseResponse {

    private String address;
    private String name;
    private String telephone;
}
