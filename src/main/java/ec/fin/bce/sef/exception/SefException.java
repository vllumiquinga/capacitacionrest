package ec.fin.bce.sef.exception;

public class SefException extends RuntimeException {

    /**
     * 
     */
    private static final long serialVersionUID = 4411557830071334207L;

    public SefException() {
        super();
    }

    public SefException(String mensaje) {
        super(mensaje);
    }

    public SefException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    public SefException(Throwable causa) {
        super(causa);
    }

}
