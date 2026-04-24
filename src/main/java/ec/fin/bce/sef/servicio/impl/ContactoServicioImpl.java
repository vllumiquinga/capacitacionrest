package ec.fin.bce.sef.servicio.impl;

import java.net.URI;
import java.util.List;

import ec.fin.bce.sef.dao.ContactoDao;
import ec.fin.bce.sef.dao.ContactoMongoDao;
import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.dto.ContactoDto;
import ec.fin.bce.sef.dto.DireccionDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.modelo.Direccion;
import ec.fin.bce.sef.servicio.ContactoServicio;
import ec.fin.bce.sef.websocket.NotificadorWebSocket;

import java.util.ArrayList;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class ContactoServicioImpl implements ContactoServicio {

	@Inject
	private ContactoDao contactoDao;

	@Inject
	private ContactoMongoDao contactoMongoDao;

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

	// **************************************************************
	// ************************** Implementacion usando JPA directamente
	// **************************

	@Override
	public List<ContactoDto> buscarContactosJpa() throws SefException {
		List<Contacto> entidades = contactoDao.findAll();
		return mapEntitiesToDtos(entidades);
	}

	@Override
	public void crearContactoJpa(ContactoDto contactoDto) throws SefException {
		Contacto contacto = mapDtoToEntity(contactoDto);
		this.crearContacto(contacto);
	}

	@Override
	public List<ContactoDto> buscarContactosJpa(ConsultaContactoDto consulta) throws SefException {
		List<Contacto> entidades = contactoDao.buscarPorFiltros(consulta);
		return mapEntitiesToDtos(entidades);
	}

	@Override
	public void crearContactoNosql(ContactoDto contactoDto) throws SefException {
		contactoMongoDao.insertar(contactoDto);
	}

	@Override
	public List<ContactoDto> obtenerContactosNosql() throws SefException {
		return contactoMongoDao.obtenerTodos();
	}

	private List<ContactoDto> mapEntitiesToDtos(List<Contacto> entidades) {
		List<ContactoDto> dtos = new ArrayList<>();
		if (entidades != null) {
			for (Contacto c : entidades) {
				ContactoDto dto = new ContactoDto();
				dto.setNombres(c.getNombres());
				dto.setApellido(c.getApellido());
				dto.setCorreo(c.getCorreo());

				if (c.getDirecciones() != null) {
					List<DireccionDto> dDtos = new ArrayList<>();
					for (Direccion d : c.getDirecciones()) {
						DireccionDto dDto = new DireccionDto();
						dDto.setTipo(d.getTipo());
						dDto.setPrincipal(d.getPrincipal());
						dDto.setSecundaria(d.getSecundaria());
						dDto.setNumero(d.getNumero());
						dDtos.add(dDto);
					}
					dto.setDirecciones(dDtos);
				}
				dtos.add(dto);
			}
		}
		return dtos;
	}

	private Contacto mapDtoToEntity(ContactoDto dto) {
		Contacto contacto = new Contacto();
		contacto.setNombres(dto.getNombres());
		contacto.setApellido(dto.getApellido());
		contacto.setCorreo(dto.getCorreo());

		if (dto.getDirecciones() != null) {
			List<Direccion> direcciones = new ArrayList<>();
			for (DireccionDto dDto : dto.getDirecciones()) {
				Direccion dir = new Direccion();
				dir.setTipo(dDto.getTipo());
				dir.setPrincipal(dDto.getPrincipal());
				dir.setSecundaria(dDto.getSecundaria());
				dir.setNumero(dDto.getNumero());
				dir.setContacto(contacto);
				direcciones.add(dir);
			}
			contacto.setDirecciones(direcciones);
		}
		return contacto;
	}
}
