package ec.fin.bce.sef.servicio.impl;

import java.util.List;

import ec.fin.bce.sef.dao.ContactoDao;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import ec.fin.bce.sef.servicio.ContactoServicio;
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
	public void crearContacto(Contacto nuevoConacto) throws SefException {		
		contactoDao.create(nuevoConacto);
	}

	@Override
	public Contacto obtenerContacto(Contacto buscaContacto) throws SefException {
		return contactoDao.find(buscaContacto.getId());

	}

	@Override
	public void actualizaContacto(Contacto actContacto) throws SefException {
		contactoDao.merge(actContacto);
		
	}

	@Override
	public void eliminaContacto(Contacto borraContacto) throws SefException {
		contactoDao.remove(borraContacto);		
	}

}
