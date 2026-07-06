package com.saurabh.expensetracker.auth.service;

import com.saurabh.expensetracker.auth.dto.RegisterRequest;
import com.saurabh.expensetracker.auth.dto.RegisterResponse;
import com.saurabh.expensetracker.user.User;
import com.saurabh.expensetracker.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public RegisterResponse register(RegisterRequest registerRequest) {

        if(userRepository.existsByEmail(registerRequest.email())){
            throw new RuntimeException("User already exists");
        }

        User user = User.builder()
                .name(registerRequest.name())
                .email(registerRequest.email())
                .passwordHash(passwordEncoder.encode(registerRequest.password()))
                .build();

        User savedUser = userRepository.save(user);

        return new RegisterResponse(savedUser.getId(),savedUser.getName(), savedUser.getEmail());
    }
}
