package io.github.challenge_forum_hub.model.topico.service.validadores.atualizar;

import io.github.challenge_forum_hub.infra.exceotions.TopicoNotFoundException;
import io.github.challenge_forum_hub.infra.exceotions.UsuarioInvalidoException;
import io.github.challenge_forum_hub.model.topico.TopicoRepository;
import io.github.challenge_forum_hub.model.topico.dto.TopicoGerenciamentoDTO;
import org.springframework.stereotype.Component;

@Component
public class ValidarUsuarioIMPL implements ValidarUsuarioTopico {

    private final TopicoRepository topicoRepository;

    public ValidarUsuarioIMPL(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    @Override
    public void validar(TopicoGerenciamentoDTO dto) {
        var topico = topicoRepository.findById(dto.idTopico());

        System.out.println("Debug:passei pelo validador");

        if (!topico.isEmpty()){
            if (topico.get().getUsuario().getId_usuario() != dto.idUsuario()){
                throw new UsuarioInvalidoException("Topico nao pertence ao usuario");
            }
        }else {
            throw  new TopicoNotFoundException("Topico nao localizado");
        }

    }
}
