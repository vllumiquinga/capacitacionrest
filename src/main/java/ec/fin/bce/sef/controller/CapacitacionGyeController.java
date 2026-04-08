package ec.fin.bce.sef.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("capacitacion")
@RequestScoped
public class CapacitacionGyeController {

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	@Path("ping")
	public String ping() {
		return "Servicios RESTful (consulta) habilitado..";
	}

}
