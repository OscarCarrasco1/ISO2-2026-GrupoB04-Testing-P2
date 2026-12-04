package es.uclm.esi.iso2.becas.excepciones;

/**
 * Excepción base que se lanza cuando los datos de un estudiante no son válidos
 * (dato fuera de rango, nulo o no numérico).
 *
 * <p>Extiende {@link IllegalArgumentException} (no comprobada): un dato inválido
 * es un error del llamante y no obliga a declarar {@code throws} en todo el código.</p>
 */
public class EstudianteInvalidoException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    public EstudianteInvalidoException(String mensaje) {
        super(mensaje);
    }
}
