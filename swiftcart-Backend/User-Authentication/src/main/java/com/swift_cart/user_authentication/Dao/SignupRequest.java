package com.swift_cart.user_authentication.Dao;

import com.swift_cart.user_authentication.Model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequest {
    private String name;
    private String password;
    private String email;
    private Role role;
}
