package org.minsait.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título do livro é obrigatório")
    @Column(nullable = false, length = 150)
    private String titulo;

    @NotBlank(message = "O nome do autor é obrigatório")
    @Column(nullable = false, length = 100)
    private String autor;

    @NotBlank(message = "O ISBN é obrigatório")
    @Size(min = 13, max = 13, message = "O ISBN deve conter exatamente 13 caracteres")
    @Column(nullable = false, unique = true, length = 13)
    private String isbn;

    @NotNull(message = "O ano da publicação é obrigatório")
    @Min(value = 1500, message = "O ano da publicação deve ser maior ou igual a 1500")
    @Max(value = 2026, message = "O ano da publicação deve ser menor ou igual a 2026")
    @Column(nullable = false)
    private Integer anoPublicacao;

    @NotNull(message = "A disponibilidade é obrigatória")
    @Column(nullable = false)
    private Boolean disponivel = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getanoAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

}
