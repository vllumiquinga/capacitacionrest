package ec.fin.bce.sef.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import ec.fin.bce.sef.exception.ValidIdentificacionPorTipo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ValidIdentificacionPorTipo
@Schema(name = "ConsultaFormularioDto", description = "Parámetros de consulta para obtener información de un formulario")
public class ConsultaFormularioDto implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -1572204159617097040L;

    @NotNull(message = "El tipo de identificación es obligatorio.")
    @NotBlank(message = "El tipo de identificación no puede tener un texto vacío.")
    @Schema(description = "Tipo de identificación del solicitante", example = "CEDULA")
    private String tipoIdentificacion;

    @NotNull(message = "La identificación es obligatoria.")
    @NotBlank(message = "La identificación no puede ser un texto vacio.")
    @Size(min = 3)
    @Schema(description = "Número de identificación", example = "1717171717")
    private String identificacion;

    @Size(min = 1)
    @Schema(description = "Número de formulario", example = "12345")
    private String numeroFormulario;

    private LocalDate fechaCorte;

    private Integer aniosVigencia;

}
