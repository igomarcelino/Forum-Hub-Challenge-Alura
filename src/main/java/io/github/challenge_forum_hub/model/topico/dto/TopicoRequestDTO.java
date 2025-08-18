package io.github.challenge_forum_hub.model.topico.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoRequestDTO(
        @NotBlank
        String titulo,
        @NotNull
        Long idUsuario,
        @NotNull
        Long idCurso,
        @NotNull
        @NotBlank
        String mensagem
) {
}
