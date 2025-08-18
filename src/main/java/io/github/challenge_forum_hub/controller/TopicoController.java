package io.github.challenge_forum_hub.controller;

import io.github.challenge_forum_hub.model.topico.TopicoRepository;
import io.github.challenge_forum_hub.model.topico.dto.TopicoRequestDTO;
import io.github.challenge_forum_hub.model.topico.dto.TopicoResponseDTO;
import io.github.challenge_forum_hub.model.topico.dto.TopicoGerenciamentoDTO;
import io.github.challenge_forum_hub.model.topico.service.TopicoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final TopicoService topicoService;

    public TopicoController(TopicoRepository topicoRepository, TopicoService topicoService) {
        this.topicoRepository = topicoRepository;
        this.topicoService = topicoService;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN') or hasAuthority('SCOPE_MODERATOR')")
    public ResponseEntity<Page<TopicoResponseDTO>> topicos(Pageable pageable){
        var topicos = topicoService.topicos(pageable);
        return ResponseEntity.ok().body(topicos);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN') or hasAuthority('SCOPE_MODERATOR')")
    public ResponseEntity<Void> criarTopico(@RequestBody @Validated TopicoRequestDTO dto){
        topicoService.criarTopico(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN') or hasAuthority('SCOPE_MODERATOR')")
    public ResponseEntity<TopicoResponseDTO> topicoById(@PathVariable Long id){
        var topico = topicoService.topicoPorId(id);
        return ResponseEntity.ok().body(topico);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN') or hasAuthority('SCOPE_MODERATOR')")
    public ResponseEntity<Void> atualizarTopico(@PathVariable Long id, @RequestBody TopicoGerenciamentoDTO dto){
        topicoService.atualizarTopico(dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping()
    @PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN') or hasAuthority('SCOPE_MODERATOR')")
    public ResponseEntity<Void> deletarTopico(@RequestBody TopicoGerenciamentoDTO dto){
        topicoService.deletarTopico(dto);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
