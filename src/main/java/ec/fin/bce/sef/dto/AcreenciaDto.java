package ec.fin.bce.sef.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AcreenciaDto implements Serializable {
    /**
    * 
    */
    private static final long serialVersionUID = 8032281954748159645L;

    private Long codigoAcreencia;

    private String codigoContribuyente;

}
