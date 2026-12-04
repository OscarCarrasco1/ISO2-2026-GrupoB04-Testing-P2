package es.uclm.esi.iso2.becas.excepciones;

/**
 * Se lanza cuando el grado de discapacidad no está en el intervalo [0 ; 100] %.
 */
public class DiscapacidadInvalidaException extends EstudianteInvalidoException {

    private static final long serialVersionUID = 1L;

    public DiscapacidadInvalidaException(int grado) {
        super("El grado de discapacidad debe estar entre 0 y 100 (valor recibido: " + grado + ")");
    }
}
