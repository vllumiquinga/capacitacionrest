package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * The persistent class for the sef_detalle_formulario database table.
 * 
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sef_detalle_formulario")
@NamedQuery(name="SefDetalleFormulario.findAll", query="SELECT s FROM SefDetalleFormulario s")
public class SefDetalleFormulario implements Serializable {
	
    private static final long serialVersionUID = 2187938389416077727L;

    @EmbeddedId
	private SefDetalleFormularioPK id;

	@Column(name="cod_estado")
	private String codEstado;

	@Column(name="cod_login_actualiza")
	private String codLoginActualiza;

	@Column(name="fec_actualiza")
	private LocalDate fecActualiza;

	@Column(name="qtx_especie")
	private BigDecimal qtxEspecie;

	@Column(name="txt_otros_comentarios")
	private String txtOtrosComentarios;

	//bi-directional many-to-one association to SefFormulario
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumns({
		@JoinColumn(name="cod_oficina", referencedColumnName="cod_oficina"),
		@JoinColumn(name="num_formulario", referencedColumnName="num_formulario"),
		@JoinColumn(name="num_secuencia", referencedColumnName="num_secuencia")
		})
	private SefFormulario sefFormulario;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumns({
        @JoinColumn(name="cod_especie", referencedColumnName="cod_especie"),
        @JoinColumn(name="tip_especie", referencedColumnName="tip_especie")
        })
	private SefEspecie sefEspecie;
	
	

}