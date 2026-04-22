package ec.fin.bce.sef.servicio.impl;

import java.net.URI;
import java.util.List;

import ec.fin.bce.sef.dao.ContactoDao;
import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.servicio.ContactoServicio;
import ec.fin.bce.sef.websocket.NotificadorWebSocket;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class ContactoServicioImpl implements ContactoServicio {

	@Inject
	private ContactoDao contactoDao;

	@Override
	public List<Contacto> obtenerContactos() throws SefException {
		return contactoDao.findAll();
	}

	@Override
	public List<Contacto> buscarContactos(ConsultaContactoDto consulta) throws SefException {
		return contactoDao.buscarPorFiltros(consulta);
	}

	@Override
	public void crearContacto(Contacto nuevoConacto) throws SefException {
		contactoDao.create(nuevoConacto);
		try {
			// Nos conectamos al servidor WebSocket en el proyecto capacitacion-jsf
			NotificadorWebSocket clienteWS = new NotificadorWebSocket(
					new URI("ws://localhost:8080/capacitacion-jsf/ws/contactos"));
			clienteWS.sendMessage("NUEVO_CONTACTO " + nuevoConacto.getNombres() + " " + nuevoConacto.getCorreo());
			clienteWS.desconectar();
		} catch (Exception e) {
			System.err.println("Error enviando notificacion websocket: " + e.getMessage());
		}
	}

	@Override
	public void crearContactos(List<Contacto> contactos) throws SefException {
		if (contactos != null) {
			for (Contacto contacto : contactos) {
				this.crearContacto(contacto);
			}
		}
	}

}
