package com.abelsaba.candidaturas.response;

public record AuthResponse(
        String token,
        String nombre,
        String email
) {
}
