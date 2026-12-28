package org.minsait.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class LivroRequestDTO {

    @NotBlank(message = "O título do livro é obrigatório.")
    @Size(max = 150, message = "O título deve ter no máximo 150 caracteres.")
    @Schema(description = "Título do livro", examples = "Meu Pé de Laranja Lima")
    String titulo;

    @NotBlank(message = "O nome do autor é obrigatório.")
    @Size(max = 100, message = "O nome do autor deve ter no máximo 100 caracteres.")
    @Schema(description = "Autor do livro", examples = "José Mauro de Vasconcelos")
    String autor;

    @NotBlank(message = "O ISBN é obrigatório.")
    @Size(min = 13, max = 13, message = "O ISBN deve conter exatamente 13 caracteres.")
    @Schema(description = "ISBN do livro", examples = "9788506086896")
    String isbn;

    @NotNull(message = "O ano da publicação é obrigatório.")
    @Min(value = 1500, message = "O ano da publicação deve ser maior ou igual a 1500.")
    @Max(value = 2027, message = "O ano da publicação deve ser menor ou igual a 2027.")
    @Schema(description = "Ano do livro", examples = "2019")
    Integer anoPublicacao;

    public LivroRequestDTO() {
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

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
}
