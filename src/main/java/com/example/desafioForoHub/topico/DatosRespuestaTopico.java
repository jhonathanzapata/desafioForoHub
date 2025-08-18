package com.example.desafioForoHub.topico;


import java.time.LocalDateTime;

public record DatosRespuestaTopico(Long id, String titulo, String mensaje, LocalDateTime fecha_de_creacion, String status,
                                   String autor, String curso) {
}
