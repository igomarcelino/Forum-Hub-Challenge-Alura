package io.github.challenge_forum_hub.model.mensagem;

public record MensagemResponseDTO(
        Long id,
        String conteudo,
        String nomeAutor
) {
    public MensagemResponseDTO(Mensagem mensagem){
        this(mensagem.getId_mensagem(), mensagem.getConteudo(), mensagem.getTopico().getUsuario().getNome());
    }
}
