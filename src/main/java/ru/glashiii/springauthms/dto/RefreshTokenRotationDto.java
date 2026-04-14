package ru.glashiii.springauthms.dto;

import ru.glashiii.springauthms.entities.RefreshToken;

public class RefreshTokenRotationDto {
    RefreshToken refreshToken;
    String unhashedToken;
}
