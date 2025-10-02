package com.big8commerce.auth.controller;

import com.big8commerce.auth.service.AuthenticationService;
import com.big8commerce.auth.service.impl.AuthenticationServiceImpl;
import com.big8commerce.model.dto.LoginResponse;
import com.big8commerce.model.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
public class LoginController {

    private final AuthenticationService authenticationService;

    public LoginController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("login")
    public LoginResponse login(@RequestBody User user) {
        return authenticationService.authenticate(user);
    }

    @PostMapping("signup")
    public User signup(@RequestBody User user) {
        return authenticationService.signUp(user);
    }

    @PostMapping("logout")
    public void logout(@RequestBody User user) {
        authenticationService.logout(user.getUsername());
    }
}
