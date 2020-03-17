package com.example.Kouvee.models.animal;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.animalia.AnimaliaResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.ManyToOne;
import javax.validation.constraints.NotNull;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalResponse extends AnimaliaResponse {

    private AnimalTypeResponse type;

    private AnimalSizeResponse size;

    private UserResponse user;
}
