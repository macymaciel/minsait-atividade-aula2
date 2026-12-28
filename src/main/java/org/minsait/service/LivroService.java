package org.minsait.service;
 
import java.util.List;
import java.util.stream.Collectors;
 
import org.minsait.dto.LivroRequestDTO;
import org.minsait.dto.LivroResponseDTO;
import org.minsait.entity.Livro;
import org.minsait.repository.LivroRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
 
@ApplicationScoped
public class LivroService {
 
    @Inject
    LivroRepository livroRepository;
 
    // Cadastrar livro
    @Transactional
    public LivroResponseDTO cadastrar(LivroRequestDTO dto) {
 
        // Verifica se o ISBN já está cadastrado
        if (livroRepository.buscarPorIsbn(dto.getIsbn()).isPresent()) {
            throw new WebApplicationException(
                "Já existe um livro cadastrado com este ISBN",
                Response.Status.CONFLICT
            );
        }
 
        Livro livro = new Livro();
 
        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
        livro.setDisponivel(true);
 
        livroRepository.salvar(livro);
 
        return converterParaDTO(livro);
    }
 
    // Listar todos os livros
    public List<LivroResponseDTO> listarTodos() {
 
        return livroRepository.listarTodos()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
 
    // Buscar livro pelo ID
    public LivroResponseDTO buscarPorId(Long id) {
 
        Livro livro = buscarLivro(id);
 
        return converterParaDTO(livro);
    }
 
    // Buscar livros pelo autor
    public List<LivroResponseDTO> buscarPorAutor(String autor) {
 
        return livroRepository.buscarPorAutor(autor)
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
 
    // Listar somente livros disponíveis
    public List<LivroResponseDTO> listarDisponiveis() {
 
        return livroRepository.buscarDisponiveis()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }
 
    // Atualizar livro
    @Transactional
    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto) {
 
        Livro livro = buscarLivro(id);
 
        // Verifica se o ISBN pertence a outro livro
        livroRepository.buscarPorIsbn(dto.getIsbn())
                .ifPresent(livroExistente -> {
 
                    if (!livroExistente.getId().equals(id)) {
                        throw new WebApplicationException(
                            "Já existe um livro cadastrado com este ISBN.",
                            Response.Status.CONFLICT
                        );
                    }
                });
 
        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setIsbn(dto.getIsbn());
        livro.setAnoPublicacao(dto.getAnoPublicacao());
 
        livroRepository.atualizar(livro);
 
        return converterParaDTO(livro);
    }
 
    // Excluir livro
    @Transactional
    public void excluir(Long id) {
 
        Livro livro = buscarLivro(id);
 
        // Não permite excluir livro emprestado
        if (!livro.getDisponivel()) {
            throw new WebApplicationException(
                "Não é permitido excluir um livro emprestado.",
                Response.Status.CONFLICT
            );
        }
 
        livroRepository.excluir(livro);
    }
 
    // Emprestar livro
    @Transactional
    public LivroResponseDTO emprestar(Long id) {
 
        Livro livro = buscarLivro(id);
 
        // Verifica se o livro já está emprestado
        if (!livro.getDisponivel()) {
            throw new WebApplicationException(
                "Livro já está emprestado.",
                Response.Status.CONFLICT
            );
        }
 
        livro.setDisponivel(false);
 
        livroRepository.atualizar(livro);
 
        return converterParaDTO(livro);
    }
 
    // Devolver livro
    @Transactional
    public LivroResponseDTO devolver(Long id) {
 
        Livro livro = buscarLivro(id);
 
        // Verifica se o livro não está emprestado
        if (livro.getDisponivel()) {
            throw new WebApplicationException(
                "Livro não está emprestado.",
                Response.Status.CONFLICT
            );
        }
 
        livro.setDisponivel(true);
 
        livroRepository.atualizar(livro);
 
        return converterParaDTO(livro);
    }
 
    // Método auxiliar para buscar livro
    private Livro buscarLivro(Long id) {
 
        return livroRepository.buscarPorId(id)
                .orElseThrow(() ->
                    new WebApplicationException(
                        "Livro não encontrado.",
                        Response.Status.NOT_FOUND
                    )
                );
    }
 
    // Converter Entity para ResponseDTO
    private LivroResponseDTO converterParaDTO(Livro livro) {
 
        return new LivroResponseDTO(
            livro.getId(),
            livro.getTitulo(),
            livro.getAutor(),
            livro.getIsbn(),
            livro.getAnoPublicacao(),
            livro.getDisponivel()
        );
    }
}
 