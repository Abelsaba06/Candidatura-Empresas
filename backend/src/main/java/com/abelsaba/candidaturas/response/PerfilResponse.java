package com.abelsaba.candidaturas.response;

import com.abelsaba.candidaturas.entity.Usuario;

public record PerfilResponse(
        String nombre,
        String email,
        String perfilProfesional
) {
    public static PerfilResponse desde(Usuario usuario) {
        return new PerfilResponse(
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getPerfilProfesional()
        );
    }
}