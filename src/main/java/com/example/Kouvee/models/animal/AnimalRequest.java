package com.example.Kouvee.models.animal;

import com.example.Kouvee.models.animalia.AnimaliaRequest;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalRequest extends AnimaliaRequest {

    private Long type;
    private Long size;
    private Long user;
}
