package com.big8commerce.auth.service;

import com.big8commerce.model.dto.LoginResponse;
import com.big8commerce.model.entity.User;

public interface AuthenticationService {

    LoginResponse authenticate(User user);

    User signUp(User user);

    void logout(String username);
}
