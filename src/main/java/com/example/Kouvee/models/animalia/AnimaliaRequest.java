package com.example.Kouvee.models.animalia;

import lombok.Data;

import java.util.Date;

@Data
public abstract class AnimaliaRequest {
    protected String name;
    protected Date birthDate;
}
