package com.big8commerce.account.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/account")
public class AccountController {

    @GetMapping("/hello")
    public String helloAccount() {
        return "Hello Account";
    }
}
