package ec.fin.bce.sef.controller;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import ec.fin.bce.sef.dto.RespuestaGeneralDto;
import ec.fin.bce.sef.dto.HateoasWrapper;
import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.dto.ContactoDto;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.servicio.ContactoServicio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.validation.Valid;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("capacitacion")
@RequestScoped
@Tag(name = "Capacitacion", description = "Endpoints para la capacitacion BCE")
public class CapacitacionGyeController {

	@Inject
	private ContactoServicio contactoServicio;

	@Context
	private UriInfo uriInfo;

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	@Path("ping")
	public String ping() {
		return "Servicios RESTful (consulta) habilitado..";
	}

	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("contactos")
	@Operation(summary = "Obtener contactos", description = "Endpoint para obtener la lista de contactos")
	@RequestBody(description = "No se requiere cuerpo para esta solicitud", required = false)
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Lista de contactos obtenida exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response obtenerContactos() {

		try {
			HateoasWrapper<List<Contacto>> wrapper = new HateoasWrapper<>(contactoServicio.obtenerContactos());
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("crear", uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class).path("contacto")
					.build().toString());

			return Response.status(Response.Status.OK).entity(wrapper)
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
	@Path("contacto")
	@Operation(summary = "Crear Contacto", description = "Endpoint para crear un contacto")
	@RequestBody(description = "Se crea un contacto", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = Contacto.class), examples = {
			@ExampleObject(name = "Ejemplo de contacto", value = "{\"nombres\": \"Juan Pérez\",\"apellido\": \"xx\",\"correo\":\"xx\"}") }))
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Contacto creado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response crearContacto(@Valid Contacto nuevoContacto) {
		try {
			contactoServicio.crearContacto(nuevoContacto);
			RespuestaGeneralDto respuesta = new RespuestaGeneralDto(Boolean.FALSE, "Contacto creado exitosamente",
					null);
			HateoasWrapper<RespuestaGeneralDto> wrapper = new HateoasWrapper<>(respuesta);
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("listado", uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class)
					.path("contactos").build().toString());

			return Response.status(Response.Status.OK)
					.entity(wrapper)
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
	@Path("contactos")
	@Operation(summary = "Crear Contactos", description = "Endpoint para crear contactos en lote")
	public Response crearContactos(@Valid List<Contacto> listaContactos) {
		try {
			contactoServicio.crearContactos(listaContactos);
			return Response.status(Response.Status.OK)
					.entity(new RespuestaGeneralDto(Boolean.FALSE, "Contactos creados exitosamente", null))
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
	@Path("buscar")
	@Operation(summary = "Buscar contactos", description = "Endpoint para buscar contactos con filtros dinámicos (LIKE)")
	@RequestBody(description = "Criterios de búsqueda para filtrar contactos", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ConsultaContactoDto.class), examples = {
			@ExampleObject(name = "Ejemplo de búsqueda", value = "{\"apellidos\": \"Perez\", \"correo\": \"bce.fin.ec\"}") }))
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Búsqueda realizada exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response buscarContactos(@Valid ConsultaContactoDto consulta) {
		try {
			List<Contacto> resultados = contactoServicio.buscarContactos(consulta);
			HateoasWrapper<List<Contacto>> wrapper = new HateoasWrapper<>(resultados);
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("listado", uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class)
					.path("contactos").build().toString());

			return Response.status(Response.Status.OK).entity(wrapper)
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, e.getMessage(), null))
					.encoding(StandardCharsets.UTF_8.name()).build();
		}
	}

	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("contactos/jpa")
	@Operation(summary = "Obtener contactos DTO", description = "Endpoint para obtener la lista de contactos usando DTOs y JPA directamente")
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Lista de contactos DTO obtenida exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response obtenerContactosJpa() {
		try {
			List<ContactoDto> resultados = contactoServicio.buscarContactosJpa();
			HateoasWrapper<List<ContactoDto>> wrapper = new HateoasWrapper<>(resultados);
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("crear",
					uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class).path("contacto/jpa")
							.build().toString());

			return Response.status(Response.Status.OK).entity(wrapper)
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, "Error al obtener contactos JPA: " + e.getMessage(),
							null))
					.build();
		}
	}

	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("contacto/jpa")
	@Operation(summary = "Crear Contacto JPA", description = "Endpoint para crear un contacto con sus direcciones usando DTO")
	@RequestBody(description = "Datos del contacto y sus direcciones", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ContactoDto.class)))
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Contacto creado exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response crearContactoJpa(@Valid ContactoDto contactoDto) {
		try {
			contactoServicio.crearContactoJpa(contactoDto);
			RespuestaGeneralDto respuesta = new RespuestaGeneralDto(Boolean.FALSE,
					"Contacto y direcciones creados exitosamente",
					null);
			HateoasWrapper<RespuestaGeneralDto> wrapper = new HateoasWrapper<>(respuesta);
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("listado", uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class)
					.path("contactos/jpa").build().toString());

			return Response.status(Response.Status.OK)
					.entity(wrapper)
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, "Error al crear contacto JPA: " + e.getMessage(),
							null))
					.build();
		}
	}

	@POST
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("buscar/jpa")
	@Operation(summary = "Buscar contactos JPA", description = "Endpoint para buscar contactos con filtros dinámicos retornando DTOs")
	@RequestBody(description = "Criterios de búsqueda", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ConsultaContactoDto.class)))
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Búsqueda realizada exitosamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = HateoasWrapper.class))),
			@APIResponse(responseCode = "500", description = "Error interno del servidor") })
	public Response buscarContactosJpa(@Valid ConsultaContactoDto consulta) {
		try {
			List<ContactoDto> resultados = contactoServicio.buscarContactosJpa(consulta);
			HateoasWrapper<List<ContactoDto>> wrapper = new HateoasWrapper<>(resultados);
			wrapper.addLink("self", uriInfo.getAbsolutePath().toString());
			wrapper.addLink("listado", uriInfo.getBaseUriBuilder().path(CapacitacionGyeController.class)
					.path("contactos/jpa").build().toString());

			return Response.status(Response.Status.OK).entity(wrapper)
					.encoding(StandardCharsets.UTF_8.name()).build();
		} catch (Exception e) {
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
					.entity(new RespuestaGeneralDto(Boolean.TRUE, "Error en búsqueda JPA: " + e.getMessage(), null))
					.build();
		}
	}
}
