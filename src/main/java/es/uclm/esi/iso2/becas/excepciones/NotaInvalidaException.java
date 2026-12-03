package es.uclm.esi.iso2.becas.excepciones;

/**
 * Se lanza cuando la nota media no está en el intervalo [0,0 ; 10,0]
 * (incluye valores no numéricos como NaN o infinito).
 */
public class NotaInvalidaException extends EstudianteInvalidoException {

    private static final long serialVersionUID = 1L;

    public NotaInvalidaException(double nota) {
        super("La nota media debe estar entre 0 y 10 (valor recibido: " + nota + ")");
    }
}
