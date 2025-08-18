package io.github.challenge_forum_hub.model.curso;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "tbl_curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_curso;
    private String nome;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;


    public Long getId_curso() {
        return id_curso;
    }

    public void setId_curso(Long id_curso) {
        this.id_curso = id_curso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object o) {

        if (o == null || getClass() != o.getClass()) return false;
        Curso curso = (Curso) o;
        return Objects.equals(id_curso, curso.id_curso) && Objects.equals(nome, curso.nome) && categoria == curso.categoria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_curso, nome, categoria);
    }
}
