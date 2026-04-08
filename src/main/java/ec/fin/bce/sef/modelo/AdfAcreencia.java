package ec.fin.bce.sef.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Data;

/**
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */
@Data
public class AdfAcreencia implements Serializable {
    
    private static final long serialVersionUID = -6266242051780733019L;
    
    @Id
    @Column(name = "cod_acreencia")
    private Long codigoAcreencia;
    
    @Column(name = "cod_contribuyente")
    private String codigoContribuyente;
        

}
