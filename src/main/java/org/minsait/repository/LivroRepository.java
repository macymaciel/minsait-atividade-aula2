package org.minsait.repository;
 
import java.util.List;
import java.util.Optional;
 
import org.minsait.entity.Livro;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
 
@ApplicationScoped
public class LivroRepository {
 
    @Inject
    EntityManager entityManager;
 
    // Cadastrar livro
    public void salvar(Livro livro) {
        entityManager.persist(livro);
    }
 
    // Listar todos os livros - ordernado pelo titulo
    public List<Livro> listarTodos() {
        return entityManager.createQuery(
            "SELECT l FROM Livro l ORDER BY l.titulo",
            Livro.class
        ).getResultList();
    }
 
    // Buscar livro pelo ID
    public Optional<Livro> buscarPorId(Long id) {
        return Optional.ofNullable(
            entityManager.find(Livro.class, id)
        );
    }
 
    // Buscar livro pelo ISBN
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return entityManager.createQuery(
            "SELECT l FROM Livro l WHERE l.isbn = :isbn",
            Livro.class
        )
        .setParameter("isbn", isbn)
        .getResultStream()
        .findFirst();
    }
 
    // Buscar livros pelo nome do autor - ordernado pelo titulo
    public List<Livro> buscarPorAutor(String autor) {
        return entityManager.createQuery(
            "SELECT l FROM Livro l " +
            "WHERE LOWER(l.autor) LIKE LOWER(:autor) ORDER BY l.titulo",
            Livro.class
        )
        .setParameter("autor", "%" + autor + "%")
        .getResultList();
    }
 
    // Buscar somente livros disponíveis - ordernado pelo titulo
    public List<Livro> buscarDisponiveis() {
        return entityManager.createQuery(
            "SELECT l FROM Livro l " +
            "WHERE l.disponivel = true ORDER BY l.titulo",
            Livro.class
        ).getResultList();
    }
 
    // Atualizar livro
    public Livro atualizar(Livro livro) {
        return entityManager.merge(livro);
    }
 
    // Excluir livro
    public void excluir(Livro livro) {
        entityManager.remove(
            entityManager.contains(livro)
                ? livro
                : entityManager.merge(livro)
        );
    }
}
 