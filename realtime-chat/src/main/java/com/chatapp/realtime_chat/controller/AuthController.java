package com.chatapp.realtime_chat.controller;


import com.chatapp.realtime_chat.dto.LoginRequest;
import com.chatapp.realtime_chat.dto.RegisterRequest;
import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.security.JwtService;
import com.chatapp.realtime_chat.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        authService.register(req);
        return "User registered!";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        User user = authService.login(req);
        return jwtService.generateToken(user.getEmail());
    }

}
