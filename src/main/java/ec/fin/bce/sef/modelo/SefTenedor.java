package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * The persistent class for the sef_tenedor database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_tenedor")
@NamedQuery(name="SefTenedor.findAll", query="SELECT s FROM SefTenedor s")
public class SefTenedor implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="ci_tenedor")
	private String ciTenedor;

	@Column(name="cod_actividad")
	private String codActividad;

	@Column(name="cod_auxiliar")
	private String codAuxiliar;

	@Column(name="cod_login_actualiza")
	private String codLoginActualiza;

	@Column(name="cod_oficina")
	private int codOficina;

	@Column(name="dir_tenedor")
	private String dirTenedor;

	@Column(name="fec_actualiza")
	private Timestamp fecActualiza;

	@Column(name="fec_nacimiento")
	private Timestamp fecNacimiento;

	@Column(name="fec_verifica_snc")
	private Timestamp fecVerificaSnc;

	@Column(name="fec_vigencia")
	private Timestamp fecVigencia;

	@Column(name="nom_tenedor")
	private String nomTenedor;

	@Column(name="num_canton")
	private BigDecimal numCanton;

	@Column(name="num_ciudad")
	private BigDecimal numCiudad;

	@Column(name="num_cuenta")
	private BigDecimal numCuenta;

	@Column(name="num_nacionalidad")
	private BigDecimal numNacionalidad;

	@Column(name="num_provincia")
	private BigDecimal numProvincia;

	@Column(name="num_telefono")
	private String numTelefono;

	@Column(name="pais_tenedor")
	private String paisTenedor;

	@Column(name="sts_control")
	private String stsControl;

	@Column(name="sts_estado")
	private String stsEstado;

	@Column(name="sts_tenedor")
	private String stsTenedor;

	@Column(name="sts_unificacion_id")
	private String stsUnificacionId;

	@Column(name="tip_identificacion")
	private String tipIdentificacion;

	@Column(name="txt_celular")
	private String txtCelular;

	@Column(name="txt_correo_electronico")
	private String txtCorreoElectronico;

	@Column(name="txt_direccion_ocupacion")
	private String txtDireccionOcupacion;

	@Column(name="txt_nombre_comercial")
	private String txtNombreComercial;

	@Column(name="txt_objeto_social")
	private String txtObjetoSocial;

	@Column(name="txt_observaciones")
	private String txtObservaciones;

	//bi-directional many-to-one association to SefFormulario
	@OneToMany(mappedBy="sefTenedor")
	private List<SefFormulario> sefFormularios;

}