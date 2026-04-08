package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * The primary key class for the sef_formulario database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SefFormularioPK implements Serializable {
	
    private static final long serialVersionUID = 7863876105823803957L;

    @Column(name="cod_oficina")
	private int codOficina;

	@Column(name="num_secuencia")
	private int numSecuencia;

	@Column(name="num_formulario")
	private String numFormulario;

	
}