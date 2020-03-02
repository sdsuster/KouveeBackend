package com.example.Kouvee.models.animalia;

import lombok.Data;

import java.sql.Date;

@Data
public abstract class AnimaliaRequest {
    protected String name;
    protected Date birthDate;
}
