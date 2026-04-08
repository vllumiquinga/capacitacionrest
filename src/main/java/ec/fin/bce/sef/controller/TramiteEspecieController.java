package ec.fin.bce.sef.controller;

import java.nio.charset.StandardCharsets;

import ec.fin.bce.sef.dto.ConsultaFormularioDto;
import ec.fin.bce.sef.dto.RespuestaGeneralDto;
import ec.fin.bce.sef.servicio.TramiteEspecieServicio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("tramite")
@RequestScoped
public class TramiteEspecieController {

    @Inject
    private TramiteEspecieServicio tramiteServicio;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("ping")
    public String ping() {
        return tramiteServicio.pingTramiteEstecie();
    }

    @POST
    @Path("info")
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })    
    public Response obtenerInformacionFormulario(@Valid ConsultaFormularioDto consultaDto) {
        try {
            return Response.status(Response.Status.OK).entity(tramiteServicio.obtenerInformacionDetalleFormuario(consultaDto))
                    .encoding(StandardCharsets.UTF_8.name()).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null)).encoding(StandardCharsets.UTF_8.name()).build();
        }
    }

    @POST
    @Path("tipoIdentificacion")
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })
    public Response ontenerTiposIdentificacion() {
        try {
            return Response.status(Response.Status.OK).entity(tramiteServicio.obtenerTiposIdentificacion())
                    .encoding(StandardCharsets.UTF_8.name()).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null)).encoding(StandardCharsets.UTF_8.name()).build();
        }
    }

}
