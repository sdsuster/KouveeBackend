package com.example.Kouvee.models.user;

import com.example.Kouvee.models.animalia.AnimaliaRequest;
import com.example.Kouvee.models.role.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest extends AnimaliaRequest {

    private String username;

    private String password;

    private String email;

    private String telephone;

    private String address;

}
