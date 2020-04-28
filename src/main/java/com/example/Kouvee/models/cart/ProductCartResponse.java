package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.animal.AnimalResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCartResponse {
    Long id;

    List<DetailProductCartResponse> productCarts;

    AnimalResponse animal;

    String address;

    String telephone;

    String name;

    Date birthDate;


}
