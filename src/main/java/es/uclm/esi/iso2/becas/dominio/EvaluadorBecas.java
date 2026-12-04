package es.uclm.esi.iso2.becas.dominio;

/**
 * Determina la beca que corresponde a un estudiante.
 *
 * <p>Se define como interfaz para que la interfaz de usuario dependa de una
 * abstracción y no de la implementación concreta de las reglas (DIP).</p>
 */
public interface EvaluadorBecas {

    /**
     * Devuelve la beca que corresponde al estudiante.
     *
     * @param estudiante estudiante a evaluar (no nulo)
     * @return tipo de beca asignada, o {@link TipoBeca#SIN_BECA} si no cumple ninguna
     * @throws IllegalArgumentException si {@code estudiante} es {@code null}
     */
    TipoBeca evaluar(Estudiante estudiante);
}
