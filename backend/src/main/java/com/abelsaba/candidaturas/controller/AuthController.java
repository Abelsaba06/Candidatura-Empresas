package com.abelsaba.candidaturas.controller;
import com.abelsaba.candidaturas.controller.service.AuthService;
import com.abelsaba.candidaturas.request.usuario.LoginRequest;
import com.abelsaba.candidaturas.request.usuario.RegistroRequest;
import com.abelsaba.candidaturas.response.AuthResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registrar(@Valid @RequestBody RegistroRequest request) {
        return service.registrar(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return service.login(request);
    }
}
