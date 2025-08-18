package io.github.challenge_forum_hub.model.topico.service.validadores.criar;

import io.github.challenge_forum_hub.model.topico.dto.TopicoRequestDTO;
import io.github.challenge_forum_hub.model.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarUsuarioExistente implements ValidadoresTopico{

    @Autowired
    UsuarioRepository usuarioRepository;

    @Override
    public void validar(TopicoRequestDTO requestDTO) {
        var usuario =  usuarioRepository.findById(requestDTO.idUsuario()).orElseThrow(() -> new RuntimeException("Usuario nao existe"));
    }
}
