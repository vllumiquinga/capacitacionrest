package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * The persistent class for the sef_formulario database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Entity
@Table(name="sef_formulario")
@NamedQuery(name="SefFormulario.findAll", query="SELECT s FROM SefFormulario s")
public class SefFormulario implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private SefFormularioPK id;

	@Column(name="cod_login_actualiza")
	private String codLoginActualiza;

	@Column(name="cod_login_autoriza")
	private String codLoginAutoriza;

	@Column(name="cod_oficina_receptora")
	private int codOficinaReceptora;

	@Column(name="cod_transaccion")
	private String codTransaccion;

	@Column(name="cod_transaccion_falso")
	private String codTransaccionFalso;

	@Column(name="fec_actualiza")
	private LocalDate fecActualiza;

	@Column(name="fec_autoriza")
	private LocalDate fecAutoriza;

	@Column(name="fec_recepcion_bce")
	private LocalDate fecRecepcionBce;

	@Column(name="fec_registro_formulario")
	private LocalDate fecRegistroFormulario;

	@Column(name="fec_verificacion")
	private LocalDate fecVerificacion;

	@Column(name="num_area")
	private BigDecimal numArea;

	@Column(name="num_area_falso")
	private BigDecimal numAreaFalso;

	@Column(name="num_tramite")
	private BigDecimal numTramite;

	@Column(name="num_tramite_falso")
	private BigDecimal numTramiteFalso;

	@Column(name="sts_formulario")
	private String stsFormulario;

	@Column(name="sts_vigencia")
	private String stsVigencia;
	
	@Column(name="ci_tenedor",insertable = false, updatable = false)
	private String ciTenedor;

	//bi-directional many-to-one association to SefDetalleFormulario
	@OneToMany(mappedBy="sefFormulario")
	private List<SefDetalleFormulario> sefDetalleFormularios;

	//bi-directional many-to-one association to SefUsuario
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="cod_usuario")
	private SefUsuario sefUsuario1;

	//bi-directional many-to-one association to SefUsuario
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="cod_supervisor")
	private SefUsuario sefUsuario2;

	//bi-directional many-to-one association to SefTenedor
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ci_tenedor")
	private SefTenedor sefTenedor;

}