package com.abelsaba.candidaturas.response;

import java.util.List;

public record AnalisisEncajeResponse(
        int puntuacion,
        String resumen,
        List<String> requisitosCumplidos,
        List<String> requisitosFaltantes,
        List<String> queDestacar,
        String recomendacion
) {
}