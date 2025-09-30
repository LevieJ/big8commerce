package com.big8commerce.core.service;

import com.big8commerce.model.entity.User;

public interface UserService {

    User getUser(String username);

    User createUser(User user);

    User updateUser(User user);
}
