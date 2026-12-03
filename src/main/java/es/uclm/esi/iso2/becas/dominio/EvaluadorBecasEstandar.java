package es.uclm.esi.iso2.becas.dominio;

import java.math.BigDecimal;

/**
 * Implementación de las reglas de concesión de becas del enunciado.
 *
 * <p><b>Reglas</b> (nota y distancia como {@code double}, renta en EUR):</p>
 * <ul>
 *   <li><b>Excelencia:</b> nota &gt;= 8,5 y renta &lt; 30.000</li>
 *   <li><b>Residencia:</b> 6,5 &lt;= nota &lt; 8,5, renta &lt; 20.000 y distancia &gt; 50 km</li>
 *   <li><b>Inclusión:</b> discapacidad &gt;= 33 % y nota &gt;= 5,0</li>
 *   <li><b>Familia Numerosa:</b> nota &gt;= 5,0, renta &lt; 15.000 y hermanos &gt;= 3</li>
 * </ul>
 *
 * <p><b>Resolución de ambigüedades:</b> si el estudiante cumple varias becas se
 * concede una sola, con la prioridad
 * Excelencia &gt; Residencia &gt; Inclusión &gt; Familia Numerosa.
 * Si no cumple ninguna se devuelve {@link TipoBeca#SIN_BECA}.</p>
 */
public class EvaluadorBecasEstandar implements EvaluadorBecas {

    // Umbrales de nota media
    static final double NOTA_EXCELENCIA = 8.5;
    static final double NOTA_MIN_RESIDENCIA = 6.5;
    static final double NOTA_APROBADO = 5.0;

    // Umbrales de renta familiar (EUR, comparación estricta "<")
    static final BigDecimal RENTA_MAX_EXCELENCIA = new BigDecimal("30000");
    static final BigDecimal RENTA_MAX_RESIDENCIA = new BigDecimal("20000");
    static final BigDecimal RENTA_MAX_FAMILIA_NUMEROSA = new BigDecimal("15000");

    // Otros umbrales
    static final double DISTANCIA_MIN_RESIDENCIA_KM = 50.0;
    static final int DISCAPACIDAD_MIN_INCLUSION = 33;
    static final int HERMANOS_MIN_FAMILIA_NUMEROSA = 3;

    @Override
    public TipoBeca evaluar(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }

        double nota = estudiante.getNotaMedia();
        BigDecimal renta = estudiante.getRentaFamiliar();
        double distancia = estudiante.getDistanciaKm();
        int discapacidad = estudiante.getGradoDiscapacidad();
        int hermanos = estudiante.getNumHermanos();

        // 1) Beca de Excelencia
        if (nota >= NOTA_EXCELENCIA && renta.compareTo(RENTA_MAX_EXCELENCIA) < 0) {
            return TipoBeca.EXCELENCIA;
        }

        // 2) Beca de Residencia
        if (nota >= NOTA_MIN_RESIDENCIA && nota < NOTA_EXCELENCIA
                && renta.compareTo(RENTA_MAX_RESIDENCIA) < 0
                && distancia > DISTANCIA_MIN_RESIDENCIA_KM) {
            return TipoBeca.RESIDENCIA;
        }

        // 3) Beca de Inclusión
        if (discapacidad >= DISCAPACIDAD_MIN_INCLUSION && nota >= NOTA_APROBADO) {
            return TipoBeca.INCLUSION;
        }

        // 4) Beca de Familia Numerosa
        if (nota >= NOTA_APROBADO
                && renta.compareTo(RENTA_MAX_FAMILIA_NUMEROSA) < 0
                && hermanos >= HERMANOS_MIN_FAMILIA_NUMEROSA) {
            return TipoBeca.FAMILIA_NUMEROSA;
        }

        // 5) No cumple ninguna
        return TipoBeca.SIN_BECA;
    }
}
