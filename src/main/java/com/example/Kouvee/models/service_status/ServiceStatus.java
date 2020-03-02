package com.example.Kouvee.models.service_status;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceStatus extends BaseEntity<ServiceStatusResponse> {
    @Column(name = ServiceStatusConstant.NAME)
    private String name;

    @Override
    public ServiceStatusResponse toResponse() {
        return null;
    }
}
