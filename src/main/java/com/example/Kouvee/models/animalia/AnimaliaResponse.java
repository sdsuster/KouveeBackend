package com.example.Kouvee.models.animalia;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.Data;

import java.util.Date;

@Data
public abstract class AnimaliaResponse extends BaseResponse {

    private String name;
    private Date birthDate;
}
