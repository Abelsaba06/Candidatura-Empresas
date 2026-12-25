package com.abelsaba.candidaturas.controller;

import com.abelsaba.candidaturas.controller.service.AuthService;
import com.abelsaba.candidaturas.controller.service.PerfilService;
import com.abelsaba.candidaturas.entity.Usuario;
import com.abelsaba.candidaturas.request.PerfilRequest;
import com.abelsaba.candidaturas.response.PerfilResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/perfil")
public class PerfilController {

    private final AuthService authService;
    private final PerfilService perfilService;

    public PerfilController(AuthService authService, PerfilService perfilService) {
        this.authService = authService;
        this.perfilService = perfilService;
    }

    @GetMapping
    public PerfilResponse obtener(Authentication authentication) {
        Usuario usuario = authService.usuarioActual(authentication.getName());
        return perfilService.obtener(usuario);
    }

    @PutMapping
    public PerfilResponse actualizar(
            Authentication authentication,
            @Valid @RequestBody PerfilRequest request
    ) {
        Usuario usuario = authService.usuarioActual(authentication.getName());
        return perfilService.actualizar(usuario, request);
    }
}