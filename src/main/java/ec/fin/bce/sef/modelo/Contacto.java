package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.util.List;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_contacto")
@Schema(name = "Contacto", description = "Entidad que representa la información de un contacto")
public class Contacto implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	@Schema(description = "Identificador único del contacto", example = "1")
	private Integer id;

	@NotBlank(message = "Los nombres son obligatorios")
	@Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
	@Column(name="nombres", nullable=false, length=100)
	@Schema(description = "Nombres del contacto", example = "Juan Carlos", required = true)
	private String nombres;

	@NotBlank(message = "El apellido es obligatorio")
	@Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
	@Column(name="apellido", nullable=false, length=100)
	@Schema(description = "Apellidos del contacto", example = "Pérez Armijos", required = true)
	private String apellido;

	@NotBlank(message = "El correo es obligatorio")
	@Email(message = "El formato del correo es inválido")
	@Size(max = 150, message = "El correo no puede exceder los 150 caracteres")
	@Column(name="correo", nullable=false, length=150)
	@Schema(description = "Correo electrónico institucional o personal", example = "juan.perez@test.fin.ec", required = true)
	private String correo;

	@OneToMany(mappedBy = "contacto", cascade = CascadeType.ALL, orphanRemoval = true)
	@Schema(description = "Lista de direcciones del contacto")
	private List<Direccion> direcciones;
}
