package es.uclm.esi.iso2.becas.dominio;

import java.math.BigDecimal;
import java.util.Objects;

import es.uclm.esi.iso2.becas.excepciones.DatoNegativoException;
import es.uclm.esi.iso2.becas.excepciones.DiscapacidadInvalidaException;
import es.uclm.esi.iso2.becas.excepciones.EstudianteInvalidoException;
import es.uclm.esi.iso2.becas.excepciones.NotaInvalidaException;

/**
 * Datos de un estudiante universitario necesarios para evaluar las becas.
 *
 * <p>Clase inmutable: todos los datos se validan en el constructor, de modo que
 * cualquier instancia de {@code Estudiante} es siempre consistente.</p>
 *
 * <ul>
 *   <li>Nota media: [0,0 ; 10,0]</li>
 *   <li>Renta familiar (EUR): &gt;= 0 y no nula</li>
 *   <li>Distancia al campus (km): &gt;= 0</li>
 *   <li>Grado de discapacidad (%): [0 ; 100]</li>
 *   <li>Número de hermanos: &gt;= 0</li>
 * </ul>
 */
public final class Estudiante {

    public static final double NOTA_MINIMA = 0.0;
    public static final double NOTA_MAXIMA = 10.0;
    public static final int DISCAPACIDAD_MINIMA = 0;
    public static final int DISCAPACIDAD_MAXIMA = 100;

    private final double notaMedia;
    private final BigDecimal rentaFamiliar;
    private final double distanciaKm;
    private final int gradoDiscapacidad;
    private final int numHermanos;

    /**
     * Crea un estudiante validando todos sus datos.
     *
     * @param notaMedia         nota media en [0, 10]
     * @param rentaFamiliar     renta familiar en euros, &gt;= 0 (no nula)
     * @param distanciaKm       distancia del domicilio al campus en km, &gt;= 0
     * @param gradoDiscapacidad grado de discapacidad en %, en [0, 100]
     * @param numHermanos       número de hermanos, &gt;= 0
     * @throws NotaInvalidaException         si la nota está fuera de [0, 10] o es NaN/infinita
     * @throws EstudianteInvalidoException   si la renta es nula
     * @throws DatoNegativoException         si la renta, la distancia o los hermanos son negativos
     *                                       (o la distancia es NaN/infinita)
     * @throws DiscapacidadInvalidaException si la discapacidad está fuera de [0, 100]
     */
    public Estudiante(double notaMedia, BigDecimal rentaFamiliar, double distanciaKm,
                      int gradoDiscapacidad, int numHermanos) {
        validarNota(notaMedia);
        validarRenta(rentaFamiliar);
        validarDistancia(distanciaKm);
        validarDiscapacidad(gradoDiscapacidad);
        validarHermanos(numHermanos);

        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaKm = distanciaKm;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numHermanos = numHermanos;
    }

    /**
     * Constructor de conveniencia que recibe la renta como {@code double}.
     * Se convierte a {@link BigDecimal} con {@link BigDecimal#valueOf(double)}.
     */
    public Estudiante(double notaMedia, double rentaFamiliar, double distanciaKm,
                      int gradoDiscapacidad, int numHermanos) {
        this(notaMedia, aBigDecimal(rentaFamiliar), distanciaKm, gradoDiscapacidad, numHermanos);
    }

    private static BigDecimal aBigDecimal(double renta) {
        if (!Double.isFinite(renta)) {
            throw new DatoNegativoException("rentaFamiliar", renta);
        }
        return BigDecimal.valueOf(renta);
    }

    private static void validarNota(double nota) {
        // Se escribe en negativo para que NaN también se considere inválido.
        if (!(nota >= NOTA_MINIMA && nota <= NOTA_MAXIMA)) {
            throw new NotaInvalidaException(nota);
        }
    }

    private static void validarRenta(BigDecimal renta) {
        if (renta == null) {
            throw new EstudianteInvalidoException("La renta familiar no puede ser nula");
        }
        if (renta.signum() < 0) {
            throw new DatoNegativoException("rentaFamiliar", renta);
        }
    }

    private static void validarDistancia(double distancia) {
        if (!(distancia >= 0) || Double.isInfinite(distancia)) {
            throw new DatoNegativoException("distanciaKm", distancia);
        }
    }

    private static void validarDiscapacidad(int grado) {
        if (grado < DISCAPACIDAD_MINIMA || grado > DISCAPACIDAD_MAXIMA) {
            throw new DiscapacidadInvalidaException(grado);
        }
    }

    private static void validarHermanos(int hermanos) {
        if (hermanos < 0) {
            throw new DatoNegativoException("numHermanos", hermanos);
        }
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public BigDecimal getRentaFamiliar() {
        return rentaFamiliar;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public int getGradoDiscapacidad() {
        return gradoDiscapacidad;
    }

    public int getNumHermanos() {
        return numHermanos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Estudiante)) {
            return false;
        }
        Estudiante otro = (Estudiante) o;
        return Double.compare(notaMedia, otro.notaMedia) == 0
                && rentaFamiliar.compareTo(otro.rentaFamiliar) == 0
                && Double.compare(distanciaKm, otro.distanciaKm) == 0
                && gradoDiscapacidad == otro.gradoDiscapacidad
                && numHermanos == otro.numHermanos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(notaMedia, rentaFamiliar.stripTrailingZeros(), distanciaKm,
                gradoDiscapacidad, numHermanos);
    }

    @Override
    public String toString() {
        return "Estudiante{notaMedia=" + notaMedia
                + ", rentaFamiliar=" + rentaFamiliar
                + ", distanciaKm=" + distanciaKm
                + ", gradoDiscapacidad=" + gradoDiscapacidad
                + ", numHermanos=" + numHermanos + "}";
    }
}
