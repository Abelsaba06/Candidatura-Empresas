package com.abelsaba.candidaturas.controller.service;

import com.abelsaba.candidaturas.EstadoCandidatura;
import com.abelsaba.candidaturas.entity.Candidatura;
import com.abelsaba.candidaturas.entity.Usuario;
import com.abelsaba.candidaturas.repository.CandidaturaRepository;
import com.abelsaba.candidaturas.request.CandidaturaRequest;
import com.abelsaba.candidaturas.response.CandidaturaResponse;
import java.time.LocalDate;
import java.util.List;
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
    public CandidaturaResponse crear(Usuario usuario, CandidaturaRequest request) {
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
        candidatura.setUsuario(usuario);

        return CandidaturaResponse.desde(repository.save(candidatura));
    }

    @Transactional(readOnly = true)
    public List<CandidaturaResponse> listar(Usuario usuario) {
        return repository.findByUsuarioOrderByCreadaEnDesc(usuario).stream()
                .map(CandidaturaResponse::desde)
                .toList();
    }

    @Transactional(readOnly = true)
    public CandidaturaResponse obtener(Usuario usuario, Long id) {
        return CandidaturaResponse.desde(buscar(usuario, id));
    }

    @Transactional
    public CandidaturaResponse actualizar(
            Usuario usuario, Long id, CandidaturaRequest request) {
        Candidatura candidatura = buscar(usuario, id);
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
    public void eliminar(Usuario usuario, Long id) {
        repository.delete(buscar(usuario, id));
    }

    private Candidatura buscar(Usuario usuario, Long id) {
        return repository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Candidatura no encontrada: " + id));
    }
}