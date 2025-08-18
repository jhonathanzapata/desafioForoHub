package com.example.desafioForoHub.topico;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionTopico(
        @NotNull Long id,
        String titulo,
        String mensaje,
        String status,
        String autor,
        String curso

) {
}
