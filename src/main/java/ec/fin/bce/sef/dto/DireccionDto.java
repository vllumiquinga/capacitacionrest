package ec.fin.bce.sef.dto;

import java.io.Serializable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "DireccionDto", description = "DTO para la transferencia de información de una dirección")
public class DireccionDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "El tipo de dirección es obligatorio")
    @Size(max = 1)
    @Schema(description = "Tipo de dirección (D: Domicilio, T: Trabajo)", example = "D", required = true)
    private String tipo;

    @NotBlank(message = "La calle principal es obligatoria")
    @Size(max = 100)
    @Schema(description = "Nombre de la calle principal", example = "Av. Amazonas", required = true)
    private String principal;

    @NotBlank(message = "La calle secundaria es obligatoria")
    @Size(max = 150)
    @Schema(description = "Nombre de la calle secundaria", example = "Corea", required = true)
    private String secundaria;

    @NotBlank(message = "El número de casa/edificio es obligatorio")
    @Size(max = 100)
    @Schema(description = "Número de identificación de la vivienda", example = "N34-121", required = true)
    private String numero;
}
