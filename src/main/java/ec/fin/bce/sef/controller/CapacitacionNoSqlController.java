package ec.fin.bce.sef.controller;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import ec.fin.bce.sef.dto.ContactoDto;
import ec.fin.bce.sef.dto.RespuestaGeneralDto;
import ec.fin.bce.sef.dto.HateoasWrapper;
import ec.fin.bce.sef.servicio.ContactoServicio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("nosql")
@RequestScoped
@Tag(name = "Capacitacion NoSQL", description = "Endpoints para la gestión de contactos en MongoDB")
public class CapacitacionNoSqlController {

    @Inject
    private ContactoServicio contactoServicio;

    @Context
    private UriInfo uriInfo;

    @POST
    @Path("contacto")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Crear contacto NoSQL", description = "Endpoint para crear un contacto en MongoDB")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Contacto creado exitosamente en NoSQL", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
            @APIResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Response crearContactoNosql(@Valid ContactoDto contactoDto) {
        try {
            contactoServicio.crearContactoNosql(contactoDto);
            RespuestaGeneralDto respuesta = new RespuestaGeneralDto(Boolean.FALSE, "Contacto creado exitosamente en MongoDB", null);
            HateoasWrapper<RespuestaGeneralDto> wrapper = new HateoasWrapper<>(respuesta);
            wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
            wrapper.addLink("listado", uriInfo.getBaseUriBuilder().path(CapacitacionNoSqlController.class).path("contactos").build().toString());

            return Response.status(Response.Status.OK)
                    .entity(wrapper)
                    .encoding(StandardCharsets.UTF_8.name()).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new RespuestaGeneralDto(Boolean.TRUE, "Error al crear contacto NoSQL: " + e.getMessage(), null))
                    .build();
        }
    }

    @GET
    @Path("contactos")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Obtener contactos NoSQL", description = "Endpoint para obtener todos los contactos almacenados en MongoDB")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Lista de contactos NoSQL obtenida exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
            @APIResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public Response obtenerContactosNosql() {
        try {
            List<ContactoDto> resultados = contactoServicio.obtenerContactosNosql();
            HateoasWrapper<List<ContactoDto>> wrapper = new HateoasWrapper<>(resultados);
            wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
            wrapper.addLink("crear", uriInfo.getBaseUriBuilder().path(CapacitacionNoSqlController.class).path("contacto").build().toString());

            return Response.status(Response.Status.OK)
                    .entity(wrapper)
                    .encoding(StandardCharsets.UTF_8.name()).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new RespuestaGeneralDto(Boolean.TRUE, "Error al obtener contactos NoSQL: " + e.getMessage(), null))
                    .build();
        }
    }
}
