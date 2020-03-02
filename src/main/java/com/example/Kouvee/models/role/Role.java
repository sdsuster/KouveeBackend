package com.example.Kouvee.models.role;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role extends BaseEntity<RoleResponse> {
    @Column(name = RoleConstant.NAME)
    private String name;

    @Column(name = RoleConstant.IS_CASHIER)
    private boolean cashier;

    @Column(name = RoleConstant.IS_CUSTOMER)
    private boolean customer;

    @Column(name = RoleConstant.IS_CUSTOMER_SERVICE)
    private boolean customerService;

    @Column(name = RoleConstant.IS_OWNER)
    private boolean owner;

    @Override
    public RoleResponse toResponse() {
        RoleResponse roleResponse = new RoleResponse();
        BeanUtils.copyProperties(this, roleResponse);
        return roleResponse;
    }


}
