package com.example.Kouvee.models.user;

import com.example.Kouvee.models.animalia.AnimaliaResponse;
import com.example.Kouvee.models.role.RoleResponse;
import lombok.*;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class UserResponse extends AnimaliaResponse {

    private String username;

    private String email;

    private String photoUrl;

    private RoleResponse role;

    private String address;

    private String telephone;

    private boolean verified;

    private Date deletedAt;
}
