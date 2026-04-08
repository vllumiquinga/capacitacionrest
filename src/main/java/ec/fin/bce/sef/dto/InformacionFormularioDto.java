package ec.fin.bce.sef.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "InformacionFormularioDto", description = "Respuesta con los datos del formuario de especies falsas")
public class InformacionFormularioDto implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -3209610061535181083L;

    @Schema(description = "Muestra el Número de Formulario.")
    private String numFormulario;
    
    @Schema(description = "Es el número de la persona que entregó la Especie.")
    private String ciTenedor;

    @Schema(description = "Fecha de Recepción del Formulario por parte del BCE.")
    private LocalDate fecRecepcionBce;

    @Schema(description = "Catidad de especies ingresadas.")
    private BigDecimal qtxEspecie;

    @Schema(description = "Estado de las especies ingresadas.")
    private String codEstado;

    @Schema(description = "Tipo de indeitificacion del tenedor.")
    private String tipIdentificacion;
    
    @Schema(description = "Descripcion de la especie ingresada.")
    private String nomEspecie;
    
    @Schema(description = "Nombre de la insititución tenedora de la especie.")
    private String nomTenedor;

}
