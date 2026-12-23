package com.abelsaba.candidaturas.response;

import com.abelsaba.candidaturas.EstadoCandidatura;
import com.abelsaba.candidaturas.entity.Candidatura;

import java.time.Instant;
import java.time.LocalDate;

public record CandidaturaResponse(
        Long id,
        String empresa,
        String puesto,
        String url,
        String descripcion,
        EstadoCandidatura estado,
        LocalDate fechaAplicacion,
        String notas,
        Instant creadaEn,
        Instant actualizadaEn
) {
    public static CandidaturaResponse desde(Candidatura c) {
        return new CandidaturaResponse(
                c.getId(), c.getEmpresa(), c.getPuesto(), c.getUrl(),
                c.getDescripcion(), c.getEstado(), c.getFechaAplicacion(),
                c.getNotas(), c.getCreadaEn(), c.getActualizadaEn());
    }
}