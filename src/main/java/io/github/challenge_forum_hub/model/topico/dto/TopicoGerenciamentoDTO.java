package io.github.challenge_forum_hub.model.topico.dto;

import io.github.challenge_forum_hub.model.topico.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoGerenciamentoDTO(
        @NotNull
        Long idTopico,
        @NotNull
        Long idUsuario,
        @NotBlank
        String novaMensagem,
        @Enumerated(EnumType.STRING)
        Status status
) {
}
