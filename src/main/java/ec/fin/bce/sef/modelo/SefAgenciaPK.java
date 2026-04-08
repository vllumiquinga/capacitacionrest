package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * The primary key class for the sef_agencia database table.
 * 
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SefAgenciaPK implements Serializable {
	
	/**
     * 
     */
    private static final long serialVersionUID = -134643200121993699L;

    @Column(name="cod_agencia")
	private long codAgencia;

	@Column(name="cod_inst")
	private String codInst;

}