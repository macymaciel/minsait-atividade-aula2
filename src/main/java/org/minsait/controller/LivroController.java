package org.minsait.controller;
 
import java.util.List;
 
import org.minsait.dto.LivroRequestDTO;
import org.minsait.dto.LivroResponseDTO;
import org.minsait.service.LivroService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
 
@Path("/livros")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LivroController {
 
    @Inject
    LivroService livroService;
 
    // Cadastrar livro
    @POST
    public Response cadastrar(@Valid LivroRequestDTO dto) {
 
        LivroResponseDTO livro = livroService.cadastrar(dto);
 
        return Response.status(Response.Status.CREATED)
                .entity(livro)
                .build();
    }
 
    // Listar todos os livros ou filtrar pelo autor
    @GET
    public Response listar(@QueryParam("autor") String autor) {
 
        List<LivroResponseDTO> livros;
 
        if (autor != null && !autor.isBlank()) {
            livros = livroService.buscarPorAutor(autor);
        } else {
            livros = livroService.listarTodos();
        }
 
        return Response.ok(livros).build();
    }
 
    // Listar somente livros disponíveis
    @GET
    @Path("/disponiveis")
    public Response listarDisponiveis() {
 
        return Response.ok(
                livroService.listarDisponiveis()
        ).build();
    }
 
    // Buscar livro pelo ID
    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
 
        return Response.ok(
                livroService.buscarPorId(id)
        ).build();
    }
 
    // Atualizar livro
    @PUT
    @Path("/{id}")
    public Response atualizar(
            @PathParam("id") Long id,
            @Valid LivroRequestDTO dto) {
 
        return Response.ok(
                livroService.atualizar(id, dto)
        ).build();
    }
 
    // Excluir livro
    @DELETE
    @Path("/{id}")
    public Response excluir(@PathParam("id") Long id) {
 
        livroService.excluir(id);
 
        return Response.noContent().build();
    }
 
    // Emprestar livro
    @PATCH
    @Path("/{id}/emprestar")
    public Response emprestar(@PathParam("id") Long id) {
 
        return Response.ok(
                livroService.emprestar(id)
        ).build();
    }
 
    // Devolver livro
    @PATCH
    @Path("/{id}/devolver")
    public Response devolver(@PathParam("id") Long id) {
 
        return Response.ok(
                livroService.devolver(id)
        ).build();
    }
}