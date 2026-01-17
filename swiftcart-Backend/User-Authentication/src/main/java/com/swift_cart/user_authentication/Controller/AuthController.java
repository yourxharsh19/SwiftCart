package com.swift_cart.user_authentication.Controller;

import com.swift_cart.user_authentication.Dao.AuthResponse;
import com.swift_cart.user_authentication.Dao.SigninRequest;
import com.swift_cart.user_authentication.Dao.SignupRequest;
import com.swift_cart.user_authentication.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> registerUser(@RequestBody SignupRequest signupRequest) {
        return ResponseEntity.ok(authService.registerUser(signupRequest));
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponse> loginUser(@RequestBody SigninRequest signinRequest) {
        return ResponseEntity.ok(authService.loginUser(signinRequest));
    }
}
