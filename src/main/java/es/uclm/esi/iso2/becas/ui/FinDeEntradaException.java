package es.uclm.esi.iso2.becas.ui;

/**
 * Se lanza cuando la entrada estándar se agota (por ejemplo, Ctrl+D) mientras
 * se espera un dato del usuario.
 */
public class FinDeEntradaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public FinDeEntradaException() {
        super("Se ha alcanzado el final de la entrada");
    }
}
