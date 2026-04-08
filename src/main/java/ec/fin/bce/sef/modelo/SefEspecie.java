package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * The persistent class for the sef_especie database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_especie")
@NamedQuery(name="SefEspecie.findAll", query="SELECT s FROM SefEspecie s")
public class SefEspecie implements Serializable {
	
    private static final long serialVersionUID = -8692820020351822353L;

    @EmbeddedId
	private SefEspeciePK id;

	@Column(name="cod_login_actualiza", length=15)
	private String codLoginActualiza;

	@Column(name="fec_actualiza")
	private Timestamp fecActualiza;

	@Column(name="nom_especie", length=50)
	private String nomEspecie;

	@Column(name="val_especie", precision=20, scale=2)
	private BigDecimal valEspecie;

}