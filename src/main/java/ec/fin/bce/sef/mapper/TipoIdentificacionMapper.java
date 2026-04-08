package ec.fin.bce.sef.mapper;

import org.modelmapper.ModelMapper;

import ec.fin.bce.sef.dto.TipoIdentificacionDto;
import ec.fin.bce.sef.modelo.SefTipoIdentificacion;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TipoIdentificacionMapper {
    
    private final ModelMapper modelMapper = new ModelMapper();

    public TipoIdentificacionDto toDTO(SefTipoIdentificacion entity) {
        return modelMapper.map(entity, TipoIdentificacionDto.class);
    }

    public SefTipoIdentificacion toEntity(TipoIdentificacionDto dto) {
        return modelMapper.map(dto, SefTipoIdentificacion.class);
    }

}
