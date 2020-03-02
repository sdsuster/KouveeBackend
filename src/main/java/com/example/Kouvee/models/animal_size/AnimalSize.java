package com.example.Kouvee.models.animal_size;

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
public class AnimalSize extends BaseEntity<AnimalSizeResponse> {
    @Column(name = AnimalSizeConstant.NAME)
    private String name;

    @Override
    public AnimalSizeResponse toResponse() {
        AnimalSizeResponse animalSizeResponse = new AnimalSizeResponse();
        BeanUtils.copyProperties(this, animalSizeResponse);
        return animalSizeResponse;
    }
}
