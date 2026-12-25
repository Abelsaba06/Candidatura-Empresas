package com.abelsaba.candidaturas.request;

import jakarta.validation.constraints.Size;

public record PerfilRequest(
        @Size(max = 8000, message = "El perfil no puede superar los 8000 caracteres")
        String perfilProfesional
) {
}
