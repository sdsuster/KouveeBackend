package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.report.MonthlyTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceCart {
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

    @OneToMany(mappedBy = "serviceCart", cascade = CascadeType.ALL)
    List<DetailServiceCart> serviceCarts;

    public ServiceCartResponse toResponse(){
        try{
            ServiceCartResponse res = ServiceCartResponse.builder()
                    .serviceCarts(serviceCarts.stream()
                            .flatMap(detailProductCart -> Stream.of(detailProductCart.toResponse()))
                            .collect(Collectors.toList()))
                    .animal(animal == null? null: animal.toResponse())
                    .name(getName())
                    .address(getAddress())
                    .birthDate(getBirthDate())
                    .telephone(getTelephone())
                    .build();
            BeanUtils.copyProperties(this, res, "serviceCarts", "animal");
            return res;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
