package com.big8commerce.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {

    private String accessToken;

    private String refreshToken;

    private long accessTokenExpTime;

    private long refreshTokenExpTime;

}
