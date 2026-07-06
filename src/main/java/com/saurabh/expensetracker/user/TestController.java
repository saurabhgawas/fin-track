package com.saurabh.expensetracker.user;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {

    private final UserRepository userRepository;

    @GetMapping
    public String createUser() {
        User user = User.builder()
                .name("Saurabh")
                .email("saurabh@test.com")
                .passwordHash("dummy")
                .createdAt(LocalDateTime.now())
                .build();
        userRepository.save(user);

        return "User Created";
    }
}
