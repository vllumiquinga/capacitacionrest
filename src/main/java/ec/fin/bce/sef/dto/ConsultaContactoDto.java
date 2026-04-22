package ec.fin.bce.sef.dto;

import java.io.Serializable;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "ConsultaContactoDto", description = "DTO para los parámetros de búsqueda de contactos")
public class ConsultaContactoDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Parte del apellido a buscar", example = "Pérez")
    @Size(min = 3, message = "Debe ingresar al menos 3 caracteres para la búsqueda por apellido")
    private String apellidos;

    @Schema(description = "Parte del correo electrónico a buscar", example = "gmail.com")
    @Size(min = 3, message = "Debe ingresar al menos 3 caracteres para la búsqueda por correo")
    private String correo;
}
