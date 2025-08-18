package io.github.challenge_forum_hub.model.mensagem;

import io.github.challenge_forum_hub.model.respostas.Resposta;
import io.github.challenge_forum_hub.model.topico.Topico;
import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "mensagem")
public class Mensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_mensagem;
    private String conteudo;

    @OneToMany(mappedBy = "mensagem", cascade = CascadeType.ALL)
    private List<Resposta> respostas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_topico")
    private Topico topico;


    public Topico getTopico() {
        return topico;
    }

    public void setTopico(Topico topico) {
        this.topico = topico;
    }

    public List<Resposta> getRespostas() {
        return respostas;
    }

    public void setRespostas(List<Resposta> respostas) {
        this.respostas = respostas;
    }

    public Long getId_mensagem() {
        return id_mensagem;
    }

    public void setId_mensagem(Long id_mensagem) {
        this.id_mensagem = id_mensagem;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mensagem mensagem = (Mensagem) o;
        return Objects.equals(id_mensagem, mensagem.id_mensagem) && Objects.equals(conteudo, mensagem.conteudo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_mensagem, conteudo);
    }
}
