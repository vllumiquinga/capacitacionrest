package ec.fin.bce.sef.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * The persistent class for the sef_controles database table.
 * 
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "sef_controles")
@NamedQuery(name = "SefControle.findAll", query = "SELECT s FROM SefControle s")
public class SefControle implements Serializable {

    private static final long serialVersionUID = 8967173306809780983L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "cod_control")
    @EqualsAndHashCode.Include
    private String codControl;

    @Column(name = "fec_control")
    private LocalDate fecControl;

    @Column(name = "nom_control")
    private String nomControl;

    @Column(name = "sec_control")
    private BigDecimal secControl;

    @Column(name = "sts_control")
    private String stsControl;

    @Column(name = "sts_sec_control")
    private String stsSecControl;

    @Column(name = "val_control")
    private BigDecimal valControl;

}