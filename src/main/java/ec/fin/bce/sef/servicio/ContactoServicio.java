package ec.fin.bce.sef.servicio;

import java.util.List;

import ec.fin.bce.sef.dto.ConsultaContactoDto;
import ec.fin.bce.sef.dto.ContactoDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.modelo.Contacto;
import jakarta.ejb.Local;

@Local
public interface ContactoServicio {

	public List<Contacto> obtenerContactos() throws SefException;

	public void crearContacto(Contacto nuevoConacto) throws SefException;

	public void crearContactos(List<Contacto> contactos) throws SefException;

	public List<ContactoDto> buscarContactosJpa() throws SefException;

	public void crearContactoJpa(ContactoDto contactoDto) throws SefException;

	public List<ContactoDto> buscarContactosJpa(ConsultaContactoDto consulta) throws SefException;

	List<Contacto> buscarContactos(ConsultaContactoDto consulta) throws SefException;

	public void crearContactoNosql(ContactoDto contactoDto) throws SefException;

	public List<ContactoDto> obtenerContactosNosql() throws SefException;
	
	
}
