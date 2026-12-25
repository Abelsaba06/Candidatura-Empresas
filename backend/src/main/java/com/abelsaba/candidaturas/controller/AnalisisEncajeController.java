package com.abelsaba.candidaturas.controller;

import com.abelsaba.candidaturas.controller.service.AnalisisEncajeService;
import com.abelsaba.candidaturas.controller.service.AuthService;
import com.abelsaba.candidaturas.entity.Usuario;
import com.abelsaba.candidaturas.response.AnalisisEncajeResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidaturas")
public class AnalisisEncajeController {

    private final AuthService authService;
    private final AnalisisEncajeService analisisEncajeService;

    public AnalisisEncajeController(
            AuthService authService,
            AnalisisEncajeService analisisEncajeService
    ) {
        this.authService = authService;
        this.analisisEncajeService = analisisEncajeService;
    }

    @PostMapping("/{id}/analisis")
    public AnalisisEncajeResponse analizar(
            Authentication authentication,
            @PathVariable Long id
    ) {
        Usuario usuario = authService.usuarioActual(authentication.getName());
        return analisisEncajeService.analizar(usuario, id);
    }
}