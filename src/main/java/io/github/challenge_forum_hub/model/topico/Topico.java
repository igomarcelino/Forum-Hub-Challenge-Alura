package io.github.challenge_forum_hub.model.topico;

import io.github.challenge_forum_hub.model.curso.Curso;
import io.github.challenge_forum_hub.model.mensagem.Mensagem;
import io.github.challenge_forum_hub.model.usuario.Usuario;
import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tbl_topico")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_topico;
    private String titulo;
    private Timestamp datacriacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso")
    private Curso curso;

    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL)
    private List<Mensagem> mensagems;


    public Topico() {
    }



    public Long getId_topico() {
        return id_topico;
    }

    public void setId_topico(Long id_topico) {
        this.id_topico = id_topico;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Timestamp getDatacriacao() {
        return datacriacao;
    }

    public void setDatacriacao(Timestamp datacriacao) {
        this.datacriacao = datacriacao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Mensagem> getMensagems() {
        return mensagems;
    }

    public void setMensagems(List<Mensagem> mensagems) {
        this.mensagems = mensagems;
    }

    public void adicionarMensagem(Mensagem mensagem){
        this.mensagems.add(mensagem);
        mensagem.setTopico(this);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Topico topico = (Topico) o;
        return Objects.equals(id_topico, topico.id_topico) && Objects.equals(titulo, topico.titulo) && Objects.equals(datacriacao, topico.datacriacao) && status == topico.status && Objects.equals(usuario, topico.usuario) && Objects.equals(curso, topico.curso) && Objects.equals(mensagems, topico.mensagems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_topico, titulo, datacriacao, status, usuario, curso, mensagems);
    }
}
