package ec.fin.bce.sef.mapper;

import org.modelmapper.ModelMapper;

import ec.fin.bce.sef.dto.AcreenciaDto;
import ec.fin.bce.sef.modelo.AdfAcreencia;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AcreenciaMapper {
    
    private final ModelMapper modelMapper = new ModelMapper();

    public AcreenciaDto toDTO(AdfAcreencia entity) {
        return modelMapper.map(entity, AcreenciaDto.class);
    }

    public AdfAcreencia toEntity(AcreenciaDto dto) {
        return modelMapper.map(dto, AdfAcreencia.class);
    }

}
