package com.abelsaba.candidaturas.controller.service;

import java.time.LocalDate;
import java.util.List;

import com.abelsaba.candidaturas.EstadoCandidatura;
import com.abelsaba.candidaturas.entity.Candidatura;
import com.abelsaba.candidaturas.repository.CandidaturaRepository;
import com.abelsaba.candidaturas.request.CandidaturaRequest;
import com.abelsaba.candidaturas.response.CandidaturaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CandidaturaService {

    private final CandidaturaRepository repository;

    public CandidaturaService(CandidaturaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CandidaturaResponse crear(CandidaturaRequest request) {
        EstadoCandidatura estado = request.estado() != null
                ? request.estado()
                : EstadoCandidatura.GUARDADA;
        LocalDate fecha = request.fechaAplicacion();
        if (fecha == null && estado == EstadoCandidatura.APLICADA) {
            fecha = LocalDate.now();
        }
        Candidatura candidatura = new Candidatura(
                request.empresa(), request.puesto(), request.url(),
                request.descripcion(), estado, fecha, request.notas());
        return CandidaturaResponse.desde(repository.save(candidatura));
    }

    @Transactional(readOnly = true)
    public List<CandidaturaResponse> listar() {
        return repository.findAll().stream()
                .map(CandidaturaResponse::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public CandidaturaResponse obtener(Long id) {
        return CandidaturaResponse.desde(buscar(id));
    }

    @Transactional
    public CandidaturaResponse actualizar(Long id, CandidaturaRequest request) {
        Candidatura candidatura = buscar(id);
        candidatura.setEmpresa(request.empresa());
        candidatura.setPuesto(request.puesto());
        candidatura.setUrl(request.url());
        candidatura.setDescripcion(request.descripcion());
        if (request.estado() != null) {
            candidatura.setEstado(request.estado());
        }
        candidatura.setFechaAplicacion(request.fechaAplicacion());
        candidatura.setNotas(request.notas());
        return CandidaturaResponse.desde(repository.save(candidatura));
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }

    private Candidatura buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Candidatura no encontrada: " + id));
    }
}