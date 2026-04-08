package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * The primary key class for the sef_especie database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SefEspeciePK implements Serializable {
	
    private static final long serialVersionUID = -4725269465430897949L;

    @Column(name="cod_especie", unique=true, nullable=false, length=5)
	private String codEspecie;

	@Column(name="tip_especie", unique=true, nullable=false, length=1)
	private String tipEspecie;

}