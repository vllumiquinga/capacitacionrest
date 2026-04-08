package ec.fin.bce.sef.dto;

import java.io.Serializable;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "TipoIdentificacionDto", description = "Respuesta de los tipos de identificación del API Rest")
public class TipoIdentificacionDto implements Serializable {
    
    /**
     * 
     */
    private static final long serialVersionUID = -4517613323449653199L;

    @Schema(description = "Código del tipo de identificacion", example = "'C','P','U'")
    private String tipoIdentificacion;
    
    @Schema(description = "Descripción de la identificación", example = "LICENCIA INTERNACIONAL")
    private String nombreIdentificacion;

}
