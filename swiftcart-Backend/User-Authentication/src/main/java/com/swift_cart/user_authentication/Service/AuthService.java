package com.swift_cart.user_authentication.Service;

import com.swift_cart.user_authentication.Dao.AuthResponse;
import com.swift_cart.user_authentication.Dao.SigninRequest;
import com.swift_cart.user_authentication.Dao.SignupRequest;
import com.swift_cart.user_authentication.Model.Role;
import com.swift_cart.user_authentication.Model.User;
import com.swift_cart.user_authentication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthService(UserRepository userRepository, JwtService jwtService, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse registerUser(SignupRequest signupRequest) {
        // check if email already exists
        if (userRepository.findByEmail(signupRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }
        User user = User.builder()
                .name(signupRequest.getName())
                .email(signupRequest.getEmail())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .role(signupRequest.getRole() != null ? signupRequest.getRole() : Role.USER)
                .build();

        userRepository.save(user);
        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }


    public AuthResponse loginUser(SigninRequest signinRequest) {
       authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(
                       signinRequest.getEmail() ,signinRequest.getPassword()));
             Optional<User> user = userRepository.findByEmail(signinRequest.getEmail());
             String jwtToken = jwtService.generateToken(user.get());
             return new AuthResponse(jwtToken);
    }
}
