package io.github.challenge_forum_hub.model.respostas;

import io.github.challenge_forum_hub.model.mensagem.Mensagem;
import io.github.challenge_forum_hub.model.topico.Topico;
import io.github.challenge_forum_hub.model.usuario.Usuario;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name ="respostas")
public class Resposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_resposta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_mensagem")
    private Mensagem mensagem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_topico")
    private Topico topico;

    @DateTimeFormat
    @Column(name = "datacriacao")
    private Timestamp dataCriacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    private String solucao;
}
