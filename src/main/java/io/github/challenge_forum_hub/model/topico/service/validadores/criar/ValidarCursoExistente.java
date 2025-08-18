package io.github.challenge_forum_hub.model.topico.service.validadores.criar;

import io.github.challenge_forum_hub.model.curso.CursoRepository;
import io.github.challenge_forum_hub.model.topico.dto.TopicoRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarCursoExistente implements ValidadoresTopico{

    @Autowired
    CursoRepository cursoRepository;

    @Override
    public void validar(TopicoRequestDTO requestDTO) {
        var curso = cursoRepository.
                findById(requestDTO.idCurso()).orElseThrow(() -> new RuntimeException("Curso Nao existe"));
    }
}
