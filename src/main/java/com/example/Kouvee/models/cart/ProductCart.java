package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.animal.Animal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCart {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY, targetEntity = Animal.class)
    Animal animal;

    @Column
    String address;

    @Column
    String telephone;

    @Column
    String name;

    @Column
    Date birthDate;

    @OneToMany(mappedBy = "productCart", cascade = CascadeType.ALL)
    List<DetailProductCart> productCarts;

    public ProductCartResponse toResponse(){
        ProductCartResponse res = ProductCartResponse.builder()
                .productCarts(productCarts.stream()
                        .flatMap(detailProductCart -> Stream.of(detailProductCart.toResponse()))
                        .collect(Collectors.toList()))
                .animal(animal == null? null: animal.toResponse())
                .name(getName())
                .address(getAddress())
                .birthDate(getBirthDate())
                .telephone(getTelephone())
                .build();
        BeanUtils.copyProperties(this, res, "productCarts", "animal");
        return  res;
    }
}
