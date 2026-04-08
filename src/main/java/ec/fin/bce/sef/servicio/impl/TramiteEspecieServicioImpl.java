package ec.fin.bce.sef.servicio.impl;

import java.util.List;

import ec.fin.bce.sef.dao.AcreenciaDao;
import ec.fin.bce.sef.dao.DetalleFormularioDao;
import ec.fin.bce.sef.dao.ParametroDao;
import ec.fin.bce.sef.dao.TipoIdentificacionDao;
import ec.fin.bce.sef.dto.ConsultaFormularioDto;
import ec.fin.bce.sef.dto.InformacionFormularioDto;
import ec.fin.bce.sef.dto.TipoIdentificacionDto;
import ec.fin.bce.sef.exception.SefException;
import ec.fin.bce.sef.mapper.TipoIdentificacionMapper;
import ec.fin.bce.sef.modelo.SefControle;
import ec.fin.bce.sef.servicio.TramiteEspecieServicio;
import ec.fin.bce.sef.util.Constantes;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

/**
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */
@Stateless
public class TramiteEspecieServicioImpl implements TramiteEspecieServicio {

    @Inject
    private DetalleFormularioDao detalleFormularioDao;

    @Inject
    private ParametroDao parametroDao;

    @Inject
    private TipoIdentificacionDao tipoIdentificacionDao;

    @Inject
    TipoIdentificacionMapper mapper;

    @Override
    public String pingTramiteEstecie() {
        return "Servicios RESTful (consulta) habilitado..";
    }

    /**
     * {@inheritDoc}
     */
    public List<InformacionFormularioDto> obtenerInformacionDetalleFormuario(ConsultaFormularioDto consulta) throws SefException {
        try {

            // Obtener la fecha consulta desde un parametro
            SefControle parametroFechaInicio = parametroDao.find(Constantes.COD_PARAM_FECHA_INICIO);
            consulta.setFechaCorte(parametroFechaInicio.getFecControl());
            // Obtener los anios de vigencia para los formuarios
            SefControle parametrosAniosVigencia = parametroDao.find(Constantes.ANIOS_VIGENCIA);
            consulta.setAniosVigencia(parametrosAniosVigencia.getValControl().intValue());
            return detalleFormularioDao.obtenerDetallesFormulario(consulta);
        } catch (Exception e) {
            throw new SefException(e.getMessage());
        }
    }

    /**
     *
     * {@inheritDoc}
     */
    public List<TipoIdentificacionDto> obtenerTiposIdentificacion() throws SefException {
        return tipoIdentificacionDao.obtenerTodosLosTiposIdentificacion();
    }

}
