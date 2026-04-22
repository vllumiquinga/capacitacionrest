package ec.fin.bce.sef.dto;

import java.io.Serializable;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "ContactoDto", description = "DTO para la transferencia de información completa de un contacto")
public class ContactoDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    @Schema(description = "Nombres del contacto", example = "Juan Carlos", required = true)
    private String nombres;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
    @Schema(description = "Apellidos del contacto", example = "Pérez Armijos", required = true)
    private String apellido;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El formato del correo es inválido")
    @Size(max = 150, message = "El correo no puede exceder los 150 caracteres")
    @Schema(description = "Correo electrónico institucional o personal", example = "juan.perez@test.fin.ec", required = true)
    private String correo;

    @Valid
    @Schema(description = "Lista de direcciones asociadas al contacto")
    private List<DireccionDto> direcciones;
}
