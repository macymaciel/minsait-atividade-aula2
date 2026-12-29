package org.minsait.exception;

import java.util.Map;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class WebApplicationExceptionMapper
        implements ExceptionMapper<WebApplicationException> {

    @Override
    public Response toResponse(WebApplicationException exception) {

        int status = exception.getResponse().getStatus();

        return Response.status(status)
                .entity(Map.of(
                    "codigo", status,
                    "mensagem", exception.getMessage()
                ))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}