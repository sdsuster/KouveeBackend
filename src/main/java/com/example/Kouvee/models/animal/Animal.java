package com.example.Kouvee.models.animal;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animalia.Animalia;
import com.example.Kouvee.models.animalia.AnimaliaResponse;
import com.example.Kouvee.models.transaction.Transaction;
import com.example.Kouvee.models.user.User;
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

    @ManyToOne(targetEntity = User.class)
    private User user;


    @Override
    public AnimalResponse toResponse() {
        AnimalResponse animalResponse = new AnimalResponse();
        BeanUtils.copyProperties(this, animalResponse);
        animalResponse.setSize(getSize().getDeletedAt() == null ?getSize().toResponse() : null);
        animalResponse.setType(getType().getDeletedAt() == null ?getType().toResponse() : null);
        if(getUser() != null){
            animalResponse.setUser(getUser().toResponse());
        }

        return animalResponse;
    }
}
