package com.example.Kouvee.models.supplier;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.*;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.NotNull;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Supplier extends BaseEntity<SupplierResponse> {

    @Column(name = SupplierConstant.ADDRESS)
    @NotNull(message = "Alamat tidak boleh kosong")
    private String address;

    @Column(name = SupplierConstant.NAME)
    @NotNull(message = "Nama tidak boleh kosong")
    private String name;

    @Column(name = SupplierConstant.TELEPHONE)
    @NotNull(message = "Telepon tidak boleh kosong")
    private String telephone;

    @Override
    public SupplierResponse toResponse() {
        SupplierResponse response = SupplierResponse.builder().build();
        BeanUtils.copyProperties(this, response);
        return response;
    }
}
