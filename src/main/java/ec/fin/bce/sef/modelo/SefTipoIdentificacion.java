package ec.fin.bce.sef.modelo;

import java.io.Serializable;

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
 * The persistent class for the sef_tipo_identificacion database table.
 * 
 */
@Data
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sef_tipo_identificacion")
@NamedQuery(name="SefTipoIdentificacion.findAll", query="SELECT s FROM SefTipoIdentificacion s")
public class SefTipoIdentificacion implements Serializable {

	/**
     * 
     */
    private static final long serialVersionUID = 6915462569145003665L;

    @Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="tip_identificacion", unique=true, nullable=false, length=2)
	private String tipIdentificacion;

	@Column(name="nom_identificacion", length=30)
	private String nomIdentificacion;

}