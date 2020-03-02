package com.example.Kouvee.models.role;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleResponse extends BaseResponse {
    private String name;

    private boolean cashier;

    private boolean customer;

    private boolean customerService;

    private boolean owner;


}
