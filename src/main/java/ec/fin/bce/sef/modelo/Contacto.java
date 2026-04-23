package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_contacto")
@Schema(description = "Entidad que representa un contacto en la base de datos")
public class Contacto implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	@Schema(description = "Identificador único del contacto", example = "1")
	private Integer id;

	@Column(name="nombres", nullable=false, length=100)
	private String nombres;

	@Column(name="apellido", nullable=false, length=100)
	private String apellido;

	@Column(name="correo", nullable=false, length=150)
	private String correo;
}
