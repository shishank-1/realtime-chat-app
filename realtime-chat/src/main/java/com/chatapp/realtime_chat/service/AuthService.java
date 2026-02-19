package com.chatapp.realtime_chat.service;



import com.chatapp.realtime_chat.dto.LoginRequest;
import com.chatapp.realtime_chat.dto.RegisterRequest;
import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterRequest req) {
        User user = User.builder()
                .name(req.name)
                .email(req.email)
                .password(passwordEncoder.encode(req.password))
                .createdAt(LocalDateTime.now())
                .build();

        return userRepository.save(user);
    }

    public User login(LoginRequest req) {
        User user = userRepository.findByEmail(req.email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(req.password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}
