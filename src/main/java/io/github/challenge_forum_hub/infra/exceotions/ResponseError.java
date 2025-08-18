package io.github.challenge_forum_hub.infra.exceotions;

import org.springframework.validation.FieldError;

public record ResponseError(
        String campo,
        String mensagem
) {
    public ResponseError(FieldError fieldError){
        this(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
