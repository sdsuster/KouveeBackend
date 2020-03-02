package com.example.Kouvee.models.animal_type;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalType extends BaseEntity<AnimalTypeResponse> {
    @Column(name = AnimalTypeConstant.NAME, unique = true)
    private String name;


    @Override
    public AnimalTypeResponse toResponse() {
        AnimalTypeResponse response = new AnimalTypeResponse();
        BeanUtils.copyProperties(this, response);
        return response;
    }
}
