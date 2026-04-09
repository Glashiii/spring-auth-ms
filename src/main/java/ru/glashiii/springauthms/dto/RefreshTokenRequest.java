package ru.glashiii.springauthms.dto;

import lombok.Data;

@Data
public class RefreshTokenRequest {
    private String refreshToken;
}
