package com.example.Kouvee.models.animal_type;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalTypeResponse  extends BaseResponse {
    private String name;
}
