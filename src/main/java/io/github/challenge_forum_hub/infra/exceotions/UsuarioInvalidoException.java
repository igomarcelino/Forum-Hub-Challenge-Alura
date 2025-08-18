package io.github.challenge_forum_hub.infra.exceotions;

public class UsuarioInvalidoException extends RuntimeException {
    public UsuarioInvalidoException(String message) {
        super(message);
    }
    public UsuarioInvalidoException(String message, Object ...params){
        super(String.format(message, params));
    }
}
