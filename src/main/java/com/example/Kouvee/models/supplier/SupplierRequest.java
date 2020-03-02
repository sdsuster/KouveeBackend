package com.example.Kouvee.models.supplier;

import lombok.*;

@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierRequest{

    private String address;
    private String name;
    private String telephone;

}
