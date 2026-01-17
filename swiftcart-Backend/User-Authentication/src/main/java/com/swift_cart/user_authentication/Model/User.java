package com.swift_cart.user_authentication.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@Entity
@Builder
@Table(name="users")
public class User implements UserDetails{

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;
     @Column(nullable=false)
    private String name;
    @Column(nullable=false)
    private String password;
    @Column(unique=true)
    private String email;
    @Column(unique=true)
    private String phone;
    private String address;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Role role =Role.USER;
    @Column(nullable=false ,updatable=false)
    private LocalDateTime createdAt;

    public User() {

    }

    @PrePersist
    public void OnCreate(){
        this.createdAt = LocalDateTime.now();
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" +role.name()));
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
