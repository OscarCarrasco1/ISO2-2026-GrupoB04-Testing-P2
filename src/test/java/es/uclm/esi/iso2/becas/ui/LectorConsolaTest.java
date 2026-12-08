package es.uclm.esi.iso2.becas.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Pruebas de LectorConsola: lectura de decimales, importes, enteros, respuestas sí/no,
 * reintentos tras formato inválido y FinDeEntradaException al agotarse la entrada.
 * Paso 3 realizado por la pareja 1.
 */
class LectorConsolaTest {

    private ByteArrayOutputStream buffer;

    private LectorConsola lectorCon(String entrada) {
        buffer = new ByteArrayOutputStream();
        return new LectorConsola(
                new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(buffer, true, StandardCharsets.UTF_8));
    }

    private String salida() {
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("leerDecimal admite coma y punto decimal y reintenta tras entrada inválida")
    void leerDecimalComaPuntoYReintento() {
        LectorConsola lector = lectorCon("abc\n  8,75  \n6.5\n");
        assertEquals(8.75, lector.leerDecimal("Nota: "));
        assertTrue(salida().contains("Valor no válido: introduce un número"), salida());
        assertEquals(6.5, lector.leerDecimal("Distancia: "));
    }

    @Test
    @DisplayName("leerImporte admite coma y punto y reintenta tras entrada inválida")
    void leerImporteComaPuntoYReintento() {
        LectorConsola lector = lectorCon("no-numero\n18500,50\n20000.00\n");
        assertEquals(new BigDecimal("18500.50"), lector.leerImporte("Renta: "));
        assertTrue(salida().contains("Valor no válido: introduce un importe"), salida());
        assertEquals(new BigDecimal("20000.00"), lector.leerImporte("Renta 2: "));
    }

    @Test
    @DisplayName("leerEntero recorta espacios y reintenta tras entrada inválida")
    void leerEnteroYReintento() {
        LectorConsola lector = lectorCon("3,5\n  33  \n");
        assertEquals(33, lector.leerEntero("Discapacidad: "));
        assertTrue(salida().contains("Valor no válido: introduce un número entero"), salida());
    }

    @ParameterizedTest(name = "\"{0}\" -> true")
    @DisplayName("leerSiNo devuelve true cuando empieza por 's' sin distinguir mayúsculas")
    @ValueSource(strings = { "s", "S", "si", "  Sí  " })
    void leerSiNoAfirmativo(String respuesta) {
        LectorConsola lector = lectorCon(respuesta + "\n");
        assertTrue(lector.leerSiNo("¿Continuar? "));
    }

    @ParameterizedTest(name = "\"{0}\" -> false")
    @DisplayName("leerSiNo devuelve false para respuestas distintas de 's'")
    @ValueSource(strings = { "n", "N", "no", "" })
    void leerSiNoNegativo(String respuesta) {
        LectorConsola lector = lectorCon(respuesta + "\n");
        assertFalse(lector.leerSiNo("¿Continuar? "));
    }

    @Test
    @DisplayName("Agotar la entrada lanza FinDeEntradaException en todos los métodos de lectura")
    void finDeEntradaLanzaExcepcion() {
        assertThrows(FinDeEntradaException.class, () -> lectorCon("").leerDecimal("Nota: "));
        assertThrows(FinDeEntradaException.class, () -> lectorCon("").leerImporte("Renta: "));
        assertThrows(FinDeEntradaException.class, () -> lectorCon("").leerEntero("Hermanos: "));
        assertThrows(FinDeEntradaException.class, () -> lectorCon("").leerSiNo("¿Otro? "));
    }
}
