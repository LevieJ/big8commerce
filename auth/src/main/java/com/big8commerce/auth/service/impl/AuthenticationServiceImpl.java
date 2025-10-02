package com.big8commerce.auth.service.impl;

import com.big8commerce.auth.service.AuthenticationService;
import com.big8commerce.core.service.JwtService;
import com.big8commerce.core.service.UserService;
import com.big8commerce.model.dto.LoginResponse;
import com.big8commerce.model.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Value("${security.jwt.access-token-exp-time}")
    private long accessTokenExpTime;

    @Value("${security.jwt.refresh-token-exp-time}")
    private long refreshTokenExpTime;

    private final UserService userService;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    private final BCryptPasswordEncoder passwordEncoder;

    public AuthenticationServiceImpl(UserService userService,
                                     AuthenticationManager authenticationManager,
                                     BCryptPasswordEncoder passwordEncoder,
                                     JwtService jwtService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse authenticate(User user) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );
        return new LoginResponse(
                jwtService.generateToken(user, accessTokenExpTime),
                jwtService.generateToken(user, refreshTokenExpTime),
                accessTokenExpTime,
                refreshTokenExpTime
        );
    }

    public User signUp(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userService.createUser(user);
    }

    @Override
    public void logout(String username) {
        User user = userService.getUser(username);
        user.setLogoutAt(new Date());
        userService.updateUser(user);
    }
}
