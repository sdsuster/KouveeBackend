package com.example.Kouvee.models.animal;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animalia.Animalia;
import com.example.Kouvee.models.animalia.AnimaliaResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotNull;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Animal extends Animalia<AnimalResponse> {

    @ManyToOne(targetEntity = AnimalType.class)
    @NotNull
    private AnimalType type;

    @ManyToOne(targetEntity = AnimalSize.class)
    @NotNull
    private AnimalSize size;


    @Override
    public AnimalResponse toResponse() {
        AnimalResponse animalResponse = new AnimalResponse();
        BeanUtils.copyProperties(this, animalResponse);
        animalResponse.setSize(getSize().toResponse());
        animalResponse.setType(getType().toResponse());
        return animalResponse;
    }
}
