package com.example.Kouvee.models.base;

import lombok.Data;

import javax.persistence.MappedSuperclass;
import java.io.Serializable;
import java.util.Date;

@MappedSuperclass
@Data
public abstract class BaseResponse implements Serializable {

    private Long id;

    private Date created;

    private String createdBy;

    private Date updated;
    
    private String updatedBy;
}
