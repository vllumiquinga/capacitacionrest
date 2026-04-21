package ec.fin.bce.sef;

import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.servers.Server;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * 
 * Clase que configura el path de los servicios REST
 * 
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */
@ApplicationPath("api")
@OpenAPIDefinition(info = @Info(title = "Capacitacion API", version = "1.0.0", description = "Servicios REST de Capacitacion", contact = @Contact(name = "rlllumiquinga", email = "rllumiquinga@bce.ec")), servers = {
		@Server(url = "http://localhost:8080/capacitaciongye-ws", description = "Local"),
		@Server(url = "https://api.midominio.com/capacitaciongye-ws", description = "Producción") }, tags = {
				@Tag(name = "Tramite", description = "Operaciones relacionadas al trámite de especies") })
public class JakartaRestConfiguration extends Application {

}
