package com.example.Kouvee.models.user;

import com.example.Kouvee.models.animalia.AnimaliaResponse;
import com.example.Kouvee.models.role.RoleResponse;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class UserResponse extends AnimaliaResponse {

    private String username;

    private String email;

    private RoleResponse role;

    private String address;

    private String telephone;
}
