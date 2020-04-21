package com.example.Kouvee.models.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Password {
    String currentPass;
    String confirmPass;
    String newPass;
}
