package es.uclm.esi.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.esi.iso2.becas.excepciones.DatoNegativoException;
import es.uclm.esi.iso2.becas.excepciones.DiscapacidadInvalidaException;
import es.uclm.esi.iso2.becas.excepciones.EstudianteInvalidoException;
import es.uclm.esi.iso2.becas.excepciones.NotaInvalidaException;

/**
 * Pruebas de la unidad U1 (constructores y métodos de Estudiante).
 * Los identificadores (EU14-EU33, DC07-DC13, MC15-MC24) son los del documento
 * ISO2-2026-GrupoB04-Testing-P2.pdf de la pareja 3.
 * Paso 3 realizado por la pareja 1.
 */
class EstudianteTest {

    // Estudiante base válido del apartado 6 (7,5 · 17.500 · 120 · 0 · 1 -> RESIDENCIA)
    private static final double NOTA_BASE = 7.5;
    private static final double RENTA_BASE = 17500.0;
    private static final double DISTANCIA_BASE = 120.0;
    private static final int DISCAPACIDAD_BASE = 0;
    private static final int HERMANOS_BASE = 1;

    // ---------- Apartado 6: Each use inválidos (EU14-EU33) ----------

    @ParameterizedTest(name = "{0}: nota={1} -> NotaInvalidaException")
    @DisplayName("Each use: notas inválidas (EU14-EU18)")
    @CsvSource({
        "EU14, -3",
        "EU15, 12",
        "EU16, -0.01",
        "EU17, 10.01",
        "EU18, NaN"
    })
    void eachUseNotaInvalida(String caso, double nota) {
        assertThrows(NotaInvalidaException.class,
                () -> new Estudiante(nota, RENTA_BASE, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @ParameterizedTest(name = "{0}: renta={1} -> DatoNegativoException")
    @DisplayName("Each use: rentas inválidas en constructor double (EU19-EU22)")
    @CsvSource({
        "EU19, -500",
        "EU20, -0.01",
        "EU21, NaN",
        "EU22, Infinity"
    })
    void eachUseRentaInvalidaDouble(String caso, double renta) {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, renta, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("EU23: renta nula en constructor BigDecimal -> EstudianteInvalidoException")
    void eu23RentaNula() {
        EstudianteInvalidoException e = assertThrows(EstudianteInvalidoException.class,
                () -> new Estudiante(NOTA_BASE, (BigDecimal) null, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
        assertEquals(EstudianteInvalidoException.class, e.getClass());
    }

    @ParameterizedTest(name = "{0}: distancia={1} -> DatoNegativoException")
    @DisplayName("Each use: distancias inválidas (EU24-EU27)")
    @CsvSource({
        "EU24, -10",
        "EU25, -0.01",
        "EU26, NaN",
        "EU27, Infinity"
    })
    void eachUseDistanciaInvalida(String caso, double distancia) {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, distancia, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @ParameterizedTest(name = "{0}: discapacidad={1} -> DiscapacidadInvalidaException")
    @DisplayName("Each use: discapacidades inválidas (EU28-EU31)")
    @CsvSource({
        "EU28, -10",
        "EU29, 150",
        "EU30, -1",
        "EU31, 101"
    })
    void eachUseDiscapacidadInvalida(String caso, int discapacidad) {
        assertThrows(DiscapacidadInvalidaException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, DISTANCIA_BASE, discapacidad, HERMANOS_BASE));
    }

    @ParameterizedTest(name = "{0}: hermanos={1} -> DatoNegativoException")
    @DisplayName("Each use: hermanos inválidos (EU32-EU33)")
    @CsvSource({
        "EU32, -2",
        "EU33, -1"
    })
    void eachUseHermanosInvalidos(String caso, int hermanos) {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, DISTANCIA_BASE, DISCAPACIDAD_BASE, hermanos));
    }

    // ---------- Apartado 8 y 9: Decisiones (DC07-DC13) y MC/DC (MC15-MC24) ----------

    @Test
    @DisplayName("DC07 / MC15: C1 (nota < 0) -> NotaInvalidaException")
    void dc07Mc15NotaMenorQueCero() {
        assertThrows(NotaInvalidaException.class,
                () -> new Estudiante(-3.0, RENTA_BASE, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("MC16: C1 (nota > 10) -> NotaInvalidaException")
    void mc16NotaMayorQueDiez() {
        assertThrows(NotaInvalidaException.class,
                () -> new Estudiante(12.0, RENTA_BASE, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("DC08 / MC17: C2 (renta nula) -> EstudianteInvalidoException")
    void dc08Mc17RentaNula() {
        EstudianteInvalidoException e = assertThrows(EstudianteInvalidoException.class,
                () -> new Estudiante(NOTA_BASE, (BigDecimal) null, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
        assertEquals(EstudianteInvalidoException.class, e.getClass());
    }

    @Test
    @DisplayName("DC09 / MC18: C3 (renta < 0) con BigDecimal y double -> DatoNegativoException")
    void dc09Mc18RentaNegativa() {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, new BigDecimal("-500"), DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, -500.0, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("DC10 / MC19: C4 (distancia < 0) -> DatoNegativoException")
    void dc10Mc19DistanciaNegativa() {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, -10.0, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("MC20: C4 (distancia infinita) -> DatoNegativoException")
    void mc20DistanciaInfinita() {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, Double.POSITIVE_INFINITY, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    @Test
    @DisplayName("DC11 / MC21: C5 (discapacidad < 0) -> DiscapacidadInvalidaException")
    void dc11Mc21DiscapacidadNegativa() {
        assertThrows(DiscapacidadInvalidaException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, DISTANCIA_BASE, -10, HERMANOS_BASE));
    }

    @Test
    @DisplayName("MC22: C5 (discapacidad > 100) -> DiscapacidadInvalidaException")
    void mc22DiscapacidadMayorQueCien() {
        assertThrows(DiscapacidadInvalidaException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, DISTANCIA_BASE, 150, HERMANOS_BASE));
    }

    @Test
    @DisplayName("DC12 / MC23: C6 (hermanos < 0) -> DatoNegativoException")
    void dc12Mc23HermanosNegativos() {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, RENTA_BASE, DISTANCIA_BASE, DISCAPACIDAD_BASE, -2));
    }

    @Test
    @DisplayName("DC13 / MC24: C7 (renta no finita en constructor double) -> DatoNegativoException")
    void dc13Mc24RentaNoFinita() {
        assertThrows(DatoNegativoException.class,
                () -> new Estudiante(NOTA_BASE, Double.NaN, DISTANCIA_BASE, DISCAPACIDAD_BASE, HERMANOS_BASE));
    }

    // ---------- Comprobaciones adicionales del objeto válido ----------

    @Test
    @DisplayName("Un estudiante válido guarda todos sus datos con ambos constructores")
    void estudianteValidoGuardaDatos() {
        BigDecimal renta = new BigDecimal("17500.50");
        Estudiante eBig = new Estudiante(8.25, renta, 60.5, 33, 2);
        assertEquals(8.25, eBig.getNotaMedia());
        assertEquals(renta, eBig.getRentaFamiliar());
        assertEquals(60.5, eBig.getDistanciaKm());
        assertEquals(33, eBig.getGradoDiscapacidad());
        assertEquals(2, eBig.getNumHermanos());

        Estudiante eDouble = new Estudiante(8.25, 17500.50, 60.5, 33, 2);
        assertEquals(eBig, eDouble);
        assertEquals(eBig.hashCode(), eDouble.hashCode());
    }

    @Test
    @DisplayName("equals y hashCode comparan todos los atributos y normalizan escala de BigDecimal")
    void equalsYHashCode() {
        Estudiante base = new Estudiante(7.5, new BigDecimal("17500"), 120.0, 15, 2);
        Estudiante mismaRentaOtraEscala = new Estudiante(7.5, new BigDecimal("17500.00"), 120.0, 15, 2);

        assertEquals(base, base);
        assertEquals(base, mismaRentaOtraEscala);
        assertEquals(base.hashCode(), mismaRentaOtraEscala.hashCode());

        assertNotEquals(base, null);
        assertNotEquals(base, "no es un estudiante");
        assertNotEquals(base, new Estudiante(8.0, new BigDecimal("17500"), 120.0, 15, 2));
        assertNotEquals(base, new Estudiante(7.5, new BigDecimal("18000"), 120.0, 15, 2));
        assertNotEquals(base, new Estudiante(7.5, new BigDecimal("17500"), 100.0, 15, 2));
        assertNotEquals(base, new Estudiante(7.5, new BigDecimal("17500"), 120.0, 33, 2));
        assertNotEquals(base, new Estudiante(7.5, new BigDecimal("17500"), 120.0, 15, 3));
    }

    @Test
    @DisplayName("toString incluye todos los campos del estudiante")
    void toStringContieneDatos() {
        Estudiante e = new Estudiante(8.5, new BigDecimal("20000"), 55.0, 33, 3);
        String texto = e.toString();
        assertTrue(texto.contains("notaMedia=8.5"), texto);
        assertTrue(texto.contains("rentaFamiliar=20000"), texto);
        assertTrue(texto.contains("distanciaKm=55.0"), texto);
        assertTrue(texto.contains("gradoDiscapacidad=33"), texto);
        assertTrue(texto.contains("numHermanos=3"), texto);
    }
}
