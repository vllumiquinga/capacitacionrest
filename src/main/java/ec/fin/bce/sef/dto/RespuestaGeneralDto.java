package ec.fin.bce.sef.dto;

import java.io.Serializable;
import java.util.List;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "RespuestaGeneralDto", description = "Respuesta estándar para errores en las respuestas del API Rest")
public class RespuestaGeneralDto implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -5276881879323954014L;

    @Schema(description = "Indica si ocurrió un error", example = "false")
    private Boolean esError;

    @Schema(description = "Mensaje de error si aplica", example = "Número de formulario inválido")
    private String mensajeError;

    @Schema(description = "Resultado de la operación, puede ser lista de objetos")
    private List<?> resultado;

}
