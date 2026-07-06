package com.saurabh.expensetracker.auth.dto;

public record RegisterResponse(
        Long id,
        String name,
        String email
) {
}
