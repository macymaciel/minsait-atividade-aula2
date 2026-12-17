package org.minsait.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LivroRequestDTO(
        @NotBlank(message = "O título do livro é obrigatório")
        @Schema(description = "Título do livro", examples = "Meu Pé de Laranja Lima")
        String titulo,

        @NotBlank(message = "O nome do autor é obrigatório")
        @Schema(description = "Autor do livro", examples = "José Mauro de Vasconcelos")
        String autor,

        @NotBlank(message = "O ISBN é obrigatório")
        @Size(min = 13, max = 13, message = "O ISBN deve conter exatamente 13 caracteres")
        @Schema(description = "ISBN do livro", examples = "978-8506086896")
        String isbn,

        @NotNull(message = "O ano da publicação é obrigatório")
        @Min(value = 1500, message = "O ano da publicação deve ser maior ou igual a 1500")
        @Max(value = 2026, message = "O ano da publicação deve ser menor ou igual a 2026")
        @Schema(description = "Ano do livro", examples = "2019")
        Integer anoPublicacao

        ) {}
