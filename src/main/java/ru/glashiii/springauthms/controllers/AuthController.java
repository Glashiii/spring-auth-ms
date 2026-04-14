package ru.glashiii.springauthms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import ru.glashiii.springauthms.dto.AuthResponse;
import ru.glashiii.springauthms.dto.RefreshTokenRequest;
import ru.glashiii.springauthms.dto.RegisterRequest;
import ru.glashiii.springauthms.dto.AuthRequest;
import ru.glashiii.springauthms.entities.RefreshToken;
import ru.glashiii.springauthms.entities.UserInfo;
import ru.glashiii.springauthms.services.AuthService;
import ru.glashiii.springauthms.services.UserInfoService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UserInfoService userInfoService;
    private final AuthService authService;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome page";
    }

    @PostMapping("/register")
    public String addNewUser(@Valid @RequestBody RegisterRequest request) {
        return userInfoService.addUser(request);
    }

    @GetMapping("/user/userProfile")
    public String userProfile() {
        return "User Profile";
    }

    @GetMapping("/admin/adminProfile")
    public String adminProfile() {
        return "Admin Profile";
    }

    @PostMapping("/login")
    public AuthResponse authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        return authService.login(authRequest);
    };

    @PostMapping("/refresh")
    public AuthResponse refreshToken(@Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
        return authService.refresh(refreshTokenRequest);
    }

}
