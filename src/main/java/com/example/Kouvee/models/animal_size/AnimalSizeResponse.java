package com.example.Kouvee.models.animal_size;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalSizeResponse extends BaseResponse {
    private String name;
}
