package com.abelsaba.candidaturas.controller;

import com.abelsaba.candidaturas.controller.service.CandidaturaService;
import com.abelsaba.candidaturas.request.CandidaturaRequest;
import com.abelsaba.candidaturas.response.CandidaturaResponse;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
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

    public CandidaturaController(CandidaturaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CandidaturaResponse> crear(@Valid @RequestBody CandidaturaRequest request) {
        CandidaturaResponse creada = service.crear(request);
        return ResponseEntity
                .created(URI.create("/api/candidaturas/" + creada.id()))
                .body(creada);
    }

    @GetMapping
    public List<CandidaturaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CandidaturaResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PutMapping("/{id}")
    public CandidaturaResponse actualizar(@PathVariable Long id,
                                          @Valid @RequestBody CandidaturaRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}