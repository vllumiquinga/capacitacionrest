package ec.fin.bce.sef.servicio;

import java.util.List;

import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import jakarta.ejb.Local;

@Local
public interface ContactoServicio {
	
	public List<Contacto> obtenerContactos() throws SefException;
	
	public void crearContacto(Contacto nuevoConacto) throws SefException;	
	
	public Contacto obtenerContacto(Contacto buscaContacto) throws SefException;
	
	public void actualizaContacto(Contacto actContacto) throws SefException;
	
	public void eliminaContacto(Contacto borraContacto) throws SefException;
}
