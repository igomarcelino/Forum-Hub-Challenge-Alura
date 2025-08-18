package io.github.challenge_forum_hub.model.topico.service.validadores.atualizar;

import io.github.challenge_forum_hub.infra.exceotions.TopicoNotFoundException;
import io.github.challenge_forum_hub.model.topico.TopicoRepository;
import io.github.challenge_forum_hub.model.topico.dto.TopicoGerenciamentoDTO;
import org.springframework.stereotype.Component;

@Component
public class ValidarTopicoExistente implements ValidarUsuarioTopico {
    private final TopicoRepository topicoRepository;

    public ValidarTopicoExistente(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    @Override
    public void validar(TopicoGerenciamentoDTO dto) {

        System.out.println("Debug:passei pelo validador");
        var topico = topicoRepository.findById(dto.idTopico());

        if (topico.isEmpty()){
            throw  new TopicoNotFoundException("Topico Nao Localizado");
        }

    }
}
