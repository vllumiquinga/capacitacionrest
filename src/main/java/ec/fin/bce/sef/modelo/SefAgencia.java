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
 * The persistent class for the sef_agencia database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_agencia")
@NamedQuery(name="SefAgencia.findAll", query="SELECT s FROM SefAgencia s")
public class SefAgencia implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private SefAgenciaPK id;

	@Column(name="cod_ciudad")
	private BigDecimal codCiudad;

	@Column(name="cod_login")
	private String codLogin;

	@Column(name="cod_login_actualiza")
	private String codLoginActualiza;

	@Column(name="cod_provincia")
	private BigDecimal codProvincia;

	@Column(name="dir_agencia")
	private String dirAgencia;

	@Column(name="fec_actualiza")
	private Timestamp fecActualiza;

	@Column(name="fec_creacion")
	private Timestamp fecCreacion;

	@Column(name="nom_agencia")
	private String nomAgencia;

	@Column(name="nom_corto")
	private String nomCorto;

	@Column(name="num_oficina")
	private BigDecimal numOficina;

	@Column(name="sts_estado")
	private String stsEstado;

	@Column(name="tel_agencia")
	private String telAgencia;


}