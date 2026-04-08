package ec.fin.bce.sef.exception;

/**
 * 
 * Enumaracion para catalogar los errores que puede tener el sistema
 * 
 * @date 31 oct 2025
 * @author rllumiquinga
 * 
 */
public enum CatalogoErrores {

    ERROR_AL_INSERTAR_REGISTRO("0016",
            "Error al insertar el nuevo registro. Posiblemente el registro ya existe o se tiene error en los datos"),
    ERROR_AL_ACTUALIZAR_REGISTRO("0017",
            "Error al actualizar el registro."),
    ERROR_AL_BORRAR_REGISTRO("0018",
            "Error al borrar el registro."),    
    ERROR_ELEMENTO_NO_ENCONTRADO("0002", "Elemento no encontrado"),
    ERROR_VARIOS_RESULTADOS("0026", "Mas de un resultado encontrado");

    private final String mensajeError;
    private final String codigoError;

    private CatalogoErrores(String codigoError, String mensajeError) {
        this.mensajeError = mensajeError;
        this.codigoError = codigoError;
    }
    
    public String getCodigoError() {
        return codigoError;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public String presentarMensaje() {
        return this.getCodigoError().concat(" ").concat(this.getMensajeError());
    }

}
