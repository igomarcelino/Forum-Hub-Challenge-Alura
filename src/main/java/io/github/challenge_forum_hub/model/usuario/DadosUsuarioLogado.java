package io.github.challenge_forum_hub.model.usuario;

public record DadosUsuarioLogado(
        String token,
        Long expiresIn
) { }
