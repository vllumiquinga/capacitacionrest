/**
 * 
 */
package ec.fin.bce.sef.servicio;

import java.util.List;

import ec.fin.bce.sef.dto.ConsultaFormularioDto;
import ec.fin.bce.sef.dto.InformacionFormularioDto;
import ec.fin.bce.sef.dto.TipoIdentificacionDto;
import ec.fin.bce.sef.exception.SefException;
import jakarta.ejb.Local;

/**
 * @author rllumiquinga
 */
@Local
public interface TramiteEspecieServicio {

    /**
     * 
     * @return texto de prueba
     */
    public String pingTramiteEstecie();

    /**
     * 
     * Metodo que obtienela informacion del detalle de formulario solo los que ya se
     * encuentren validados y que cumplan con las fecha indicadas en las reglas de negocio
     * 
     * @param consulta
     * @return
     * @throws SefException
     */
    public List<InformacionFormularioDto> obtenerInformacionDetalleFormuario(ConsultaFormularioDto consulta) throws SefException;
    
    /**
     * 
     * Metodo que obtiene los tipos de identificacion disponibles en el sistema SEF 
     *
     * @return
     * @throws SefException
     */
    public List<TipoIdentificacionDto> obtenerTiposIdentificacion() throws SefException;

}
