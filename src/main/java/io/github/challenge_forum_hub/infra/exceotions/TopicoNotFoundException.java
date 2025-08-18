package io.github.challenge_forum_hub.infra.exceotions;

public class TopicoNotFoundException extends RuntimeException{
    public TopicoNotFoundException(String message) {
        super(message);
    }
    public TopicoNotFoundException(String message, Object ...params) {
        super(String.format(message, params));
    }

}
