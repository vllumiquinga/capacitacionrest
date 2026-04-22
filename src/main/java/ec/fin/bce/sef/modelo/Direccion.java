package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sef_direccion")
@Schema(name = "Direccion", description = "Entidad que representa la dirección de un contacto")
public class Direccion implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Schema(description = "Identificador único de la dirección", example = "1")
    private Integer id;

    @NotBlank(message = "El tipo de dirección es obligatorio")
    @Size(max = 1)
    @Column(name = "tipo", nullable = false, length = 1)
    @Schema(description = "Tipo de dirección (D: Domicilio, T: Trabajo)", example = "D", required = true)
    private String tipo;

    @NotBlank(message = "La calle principal es obligatoria")
    @Size(max = 100)
    @Column(name = "principal", nullable = false, length = 100)
    @Schema(description = "Nombre de la calle principal", example = "Av. Amazonas", required = true)
    private String principal;

    @NotBlank(message = "La calle secundaria es obligatoria")
    @Size(max = 150)
    @Column(name = "secundaria", nullable = false, length = 150)
    @Schema(description = "Nombre de la calle secundaria", example = "Corea", required = true)
    private String secundaria;

    @NotBlank(message = "El número de casa/edificio es obligatorio")
    @Size(max = 100)
    @Column(name = "numero", nullable = false, length = 100)
    @Schema(description = "Número de identificación de la vivienda", example = "N34-121", required = true)
    private String numero;

    @ManyToOne
    @JoinColumn(name = "id_contacto", nullable = false)
    @NotNull(message = "El contacto es obligatorio")
    @ToString.Exclude    
    @Schema(description = "Contacto asociado a esta dirección")
    private Contacto contacto;
}
