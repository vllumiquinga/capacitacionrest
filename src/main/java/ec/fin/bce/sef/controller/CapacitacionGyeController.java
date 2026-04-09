package ec.fin.bce.sef.controller;

import java.util.List;

import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.servicio.ContactoServicio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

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
	public List<Contacto> obtenerContactos(){
		return contactoServicio.obtenerContactos();
	}

}
