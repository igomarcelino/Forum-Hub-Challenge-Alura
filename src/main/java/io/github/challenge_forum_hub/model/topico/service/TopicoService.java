package io.github.challenge_forum_hub.model.topico.service;

import io.github.challenge_forum_hub.infra.exceotions.TopicoNotFoundException;
import io.github.challenge_forum_hub.model.curso.CursoRepository;
import io.github.challenge_forum_hub.model.mensagem.Mensagem;
import io.github.challenge_forum_hub.model.mensagem.MensagemRepository;
import io.github.challenge_forum_hub.model.topico.Status;
import io.github.challenge_forum_hub.model.topico.Topico;
import io.github.challenge_forum_hub.model.topico.TopicoRepository;
import io.github.challenge_forum_hub.model.topico.dto.TopicoRequestDTO;
import io.github.challenge_forum_hub.model.topico.dto.TopicoResponseDTO;
import io.github.challenge_forum_hub.model.topico.dto.TopicoGerenciamentoDTO;
import io.github.challenge_forum_hub.model.topico.service.validadores.atualizar.ValidarUsuarioTopico;
import io.github.challenge_forum_hub.model.topico.service.validadores.criar.ValidadoresTopico;
import io.github.challenge_forum_hub.model.usuario.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final List<ValidadoresTopico> validadoresTopicos;
    private final CursoRepository cursoRepository;
    private final MensagemRepository mensagemRepository;
    private final List<ValidarUsuarioTopico> validadoresUsuariosTopico;

    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, List<ValidadoresTopico> validadoresTopicos, CursoRepository cursoRepository, MensagemRepository mensagemRepository, List<ValidarUsuarioTopico> validadoresUsuariosTopico) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.validadoresTopicos = validadoresTopicos;
        this.cursoRepository = cursoRepository;
        this.mensagemRepository = mensagemRepository;
        this.validadoresUsuariosTopico = validadoresUsuariosTopico;
    }



    public Page<TopicoResponseDTO> topicos(Pageable pageable){
        return topicoRepository.findAll(pageable).map(TopicoResponseDTO::new);
    }

    public void criarTopico(TopicoRequestDTO dto){

        validadoresTopicos.forEach(validador -> validador.validar(dto));

        var usuario = usuarioRepository.findById(dto.idUsuario()).orElseThrow();
        var curso = cursoRepository.findById(dto.idCurso()).orElseThrow();
        var mensagem = new Mensagem();
        mensagem.setConteudo(dto.mensagem());

        var topico = new Topico();
        topico.setTitulo(dto.titulo());
        topico.setDatacriacao(Timestamp.from(Instant.now()));
        topico.setStatus(Status.NAO_RESPONDIDO);
        topico.setUsuario(usuario);
        topico.setCurso(curso);

        mensagem.setTopico(topico);
        topico.setMensagems(List.of(mensagem));


        topicoRepository.save(topico);
    }

    public TopicoResponseDTO topicoPorId(Long id){
        return topicoRepository
                .findById(id)
                .map(TopicoResponseDTO::new)
                .orElseThrow(() -> new TopicoNotFoundException("Topico nao localizado"));
    }

    @Transactional
    public void atualizarTopico(TopicoGerenciamentoDTO dto){
        validadoresUsuariosTopico.forEach(requestDto -> requestDto.validar(dto));

        var topico = topicoRepository.findById(dto.idTopico()).orElseThrow();

        Mensagem mensagem = new Mensagem();
        mensagem.setConteudo(dto.novaMensagem());
        topico.adicionarMensagem(mensagem);
    }

    @Transactional
    public void deletarTopico(TopicoGerenciamentoDTO dto){
        validadoresUsuariosTopico.forEach(impl -> impl.validar(dto));
        topicoRepository.deleteById(dto.idTopico());
    }

}
