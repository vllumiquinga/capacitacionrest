package ec.fin.bce.sef.controller;

import java.nio.charset.StandardCharsets;

import ec.fin.bce.sef.dto.RespuestaGeneralDto;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.servicio.ContactoServicio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("capacitacion")
@RequestScoped
public class CapacitacionGyeController {

	@Inject
	private ContactoServicio contactoServicio;

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	@Path("ping")
	public String ping() {
		return "Servicios RESTful (consulta) habilitado..";
	}

	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Path("obtenerContactos")
	public Response obtenerContactos() {

		try {
			return Response.status(Response.Status.OK).entity(contactoServicio.obtenerContactos())
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}
	
	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("crearContacto")
	public Response crearContacto(Contacto nuevoContacto) {
		try {
			contactoServicio.crearContacto(nuevoContacto);
			return Response.status(Response.Status.OK)
					.entity(new RespuestaGeneralDto(Boolean.FALSE, "Contacto creado exitosamente", null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}
	
	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("buscaContacto")
	public Response buscaContacto(Contacto buscaContacto) {
		try {
			return Response.status(Response.Status.OK).entity(contactoServicio.obtenerContacto(buscaContacto))
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}
	
	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("actualizaContacto")
	public Response actualizaContacto(Contacto actContacto) {
		try {
			contactoServicio.actualizaContacto(actContacto);
			return Response.status(Response.Status.OK)
					.entity(new RespuestaGeneralDto(Boolean.FALSE, "Contacto actualizado exitosamente", null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}
	
	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("eliminaContacto")
	public Response eliminaContacto(Contacto borraContacto) {
		try {
			contactoServicio.eliminaContacto(borraContacto);
			return Response.status(Response.Status.OK)
					.entity(new RespuestaGeneralDto(Boolean.FALSE, "Contacto eliminado exitosamente", null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}
}
