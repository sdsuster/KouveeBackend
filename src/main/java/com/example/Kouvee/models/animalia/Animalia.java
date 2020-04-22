package com.example.Kouvee.models.animalia;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import java.util.Date;

@MappedSuperclass
@Data
public abstract class Animalia<T extends AnimaliaResponse> extends BaseEntity<T> {
    @Column(name = AnimaliaConstant.NAME)
    private String name;
    @Column(name = AnimaliaConstant.BIRTHDATE)
    private Date birthDate;

}
