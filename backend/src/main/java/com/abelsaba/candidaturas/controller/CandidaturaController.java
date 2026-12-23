package com.abelsaba.candidaturas.controller;

import com.abelsaba.candidaturas.controller.service.AuthService;
import com.abelsaba.candidaturas.controller.service.CandidaturaService;
import com.abelsaba.candidaturas.entity.Usuario;
import com.abelsaba.candidaturas.request.CandidaturaRequest;
import com.abelsaba.candidaturas.response.CandidaturaResponse;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidaturas")
public class CandidaturaController {

    private final CandidaturaService service;
    private final AuthService authService;

    public CandidaturaController(
            CandidaturaService service, AuthService authService) {
        this.service = service;
        this.authService = authService;
    }

    @PostMapping
    public ResponseEntity<CandidaturaResponse> crear(
            Authentication authentication,
            @Valid @RequestBody CandidaturaRequest request) {
        CandidaturaResponse creada =
                service.crear(usuarioActual(authentication), request);

        return ResponseEntity
                .created(URI.create("/api/candidaturas/" + creada.id()))
                .body(creada);
    }

    @GetMapping
    public List<CandidaturaResponse> listar(Authentication authentication) {
        return service.listar(usuarioActual(authentication));
    }

    @GetMapping("/{id}")
    public CandidaturaResponse obtener(
            Authentication authentication, @PathVariable Long id) {
        return service.obtener(usuarioActual(authentication), id);
    }

    @PutMapping("/{id}")
    public CandidaturaResponse actualizar(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody CandidaturaRequest request) {
        return service.actualizar(
                usuarioActual(authentication), id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            Authentication authentication, @PathVariable Long id) {
        service.eliminar(usuarioActual(authentication), id);
        return ResponseEntity.noContent().build();
    }

    private Usuario usuarioActual(Authentication authentication) {
        return authService.usuarioActual(authentication.getName());
    }
}