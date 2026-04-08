package ec.fin.bce.sef.enums;

import java.util.ArrayList;
import java.util.List;

import ec.fin.bce.sef.dto.TipoIdentificacionDto;

public enum EnumTipoIdentificacionSef {
    
    P("PASAPORTE"),
    C("CEDULA IDENTIDAD NACIONAL"),
    I("IDENTIFICACION INTERNACIONAL"),
    L("LICENCIA INTERNACIONAL"),
    R("RUC"),
    U("OTROS");
    
    private String nombreIdentificacion;
    
    private EnumTipoIdentificacionSef() {
        
    }
    
    private EnumTipoIdentificacionSef(String nombre) {
        this.nombreIdentificacion = nombre;
    }
    
    public static List<EnumTipoIdentificacionSef> tiposValidosConsulta() {
        List<EnumTipoIdentificacionSef> tiposConsulta = new ArrayList<>();
        tiposConsulta.add(EnumTipoIdentificacionSef.P);
        tiposConsulta.add(EnumTipoIdentificacionSef.C);
        tiposConsulta.add(EnumTipoIdentificacionSef.R);
        return tiposConsulta;
    }
    
    public String getNombreIdentificacion() {
        return this.nombreIdentificacion;
    }
    
    public TipoIdentificacionDto toDto() {
        return new TipoIdentificacionDto(
                this.name(),
                this.nombreIdentificacion
        );
    }
    

}
