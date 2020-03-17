package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceCartResponse {
    Long id;

    List<DetailServiceCartResponse> serviceCarts;

    AnimalResponse animal;

    String address;

    String telephone;

    String name;

    Date birthDate;

}
