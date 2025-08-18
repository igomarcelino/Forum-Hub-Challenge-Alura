package io.github.challenge_forum_hub.model.topico.dto;

import io.github.challenge_forum_hub.model.mensagem.MensagemResponseDTO;
import io.github.challenge_forum_hub.model.topico.Status;
import io.github.challenge_forum_hub.model.topico.Topico;

import java.sql.Timestamp;
import java.util.List;

public record TopicoResponseDTO(
    Long id,
    String titulo,
    Timestamp datacriaca,
    Status status,
    String autor,
    List<MensagemResponseDTO> mensagems
) {
    public TopicoResponseDTO(Topico topico){
        this(topico.getId_topico(), topico.getTitulo(), topico.getDatacriacao(),topico.getStatus(),topico.getUsuario().getNome(),topico.getMensagems().stream()
                .map(MensagemResponseDTO::new)
                .toList());
    }
}
