package com.abelsaba.candidaturas.request;

import com.abelsaba.candidaturas.EstadoCandidatura;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;


public record CandidaturaRequest(
        @NotBlank @Size(max = 150) String empresa,
        @NotBlank @Size(max = 150) String puesto,
        @Size(max = 500) String url,
        String descripcion,
        EstadoCandidatura estado,
        LocalDate fechaAplicacion,
        String notas
){
}