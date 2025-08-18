package io.github.challenge_forum_hub.controller;

import io.github.challenge_forum_hub.model.usuario.DadosUsuarioLogado;
import io.github.challenge_forum_hub.model.usuario.dto.UsuarioRequestLoginDTO;
import io.github.challenge_forum_hub.service.AutenticacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {


    private final AutenticacaoService autenticacaoService;


    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }


    @PostMapping
    public ResponseEntity<DadosUsuarioLogado> logar(@RequestBody UsuarioRequestLoginDTO dto){
        var usuario = autenticacaoService.login(dto);

        return ResponseEntity.ok().body(usuario);
    }
}
