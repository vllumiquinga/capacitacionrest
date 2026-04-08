package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * The primary key class for the sef_detalle_formulario database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class SefDetalleFormularioPK implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -6269660563358815468L;

    @Column(name = "cod_oficina", insertable = false, updatable = false)
    private Integer codOficina;

    @Column(name = "num_secuencia", insertable = false, updatable = false)
    private Integer numSecuencia;

    @Column(name = "num_formulario", insertable = false, updatable = false)
    private String numFormulario;

    @Column(name = "cod_especie", insertable = false, updatable = false)
    private String codEspecie;

    @Column(name = "tip_especie", insertable = false, updatable = false)
    private String tipEspecie;

    @Column(name = "num_serie")
    private String numSerie;

    @Column(name = "num_serie_verificacion")
    private String numSerieVerificacion;

    @Column(name = "num_federal_reserve_bank")
    private String numFederalReserveBank;

    @Column(name = "num_serie_anual")
    private String numSerieAnual;

    @Column(name = "num_letra_frontal")
    private String numLetraFrontal;

    @Column(name = "num_frontal")
    private String numFrontal;

    @Column(name = "num_posterior")
    private String numPosterior;

}