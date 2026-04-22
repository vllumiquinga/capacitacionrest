package ec.fin.bce.sef.servicio;

import java.util.List;

import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import jakarta.ejb.Local;

@Local
public interface ContactoServicio {

	public List<Contacto> obtenerContactos() throws SefException;

	public void crearContacto(Contacto nuevoConacto) throws SefException;

	public void crearContactos(List<Contacto> contactos) throws SefException;

	public List<Contacto> buscarContactos(ConsultaContactoDto consulta) throws SefException;
}
