package ru.glashiii.springauthms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import ru.glashiii.springauthms.dto.RegisterRequest;
import ru.glashiii.springauthms.entities.AuthRequest;
import ru.glashiii.springauthms.entities.UserInfo;
import ru.glashiii.springauthms.services.JwtService;
import ru.glashiii.springauthms.services.UserInfoService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserInfoService userInfoService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome page";
    }

    @PostMapping("/addNewUser")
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

    @PostMapping("/generateToken")
    public String authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );

        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getUsername());
        } else {
            throw new UsernameNotFoundException("Username not found");
        }
    }

}
