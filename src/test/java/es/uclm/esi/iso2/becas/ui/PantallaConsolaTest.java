package es.uclm.esi.iso2.becas.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import es.uclm.esi.iso2.becas.dominio.TipoBeca;

/**
 * Pruebas de PantallaConsola: formato de bienvenida, resultados, errores y despedida.
 * Paso 3 realizado por la pareja 1.
 */
class PantallaConsolaTest {

    private static final String NL = System.lineSeparator();

    private ByteArrayOutputStream buffer;
    private PantallaConsola pantalla;

    @BeforeEach
    void preparar() {
        buffer = new ByteArrayOutputStream();
        pantalla = new PantallaConsola(new PrintStream(buffer, true, StandardCharsets.UTF_8));
    }

    private String salida() {
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("mostrarBienvenida escribe la cabecera esperada")
    void mostrarBienvenida() {
        pantalla.mostrarBienvenida();
        assertEquals("=== Asignación de becas universitarias ===" + NL, salida());
    }

    @Test
    @DisplayName("mostrarResultado muestra la beca asignada con su descripción")
    void mostrarResultado() {
        pantalla.mostrarResultado(TipoBeca.EXCELENCIA);
        assertEquals("Beca asignada: " + TipoBeca.EXCELENCIA + NL, salida());
    }

    @Test
    @DisplayName("mostrarError antepone 'Error: '")
    void mostrarError() {
        pantalla.mostrarError("dato fuera de rango");
        assertEquals("Error: dato fuera de rango" + NL, salida());
    }

    @Test
    @DisplayName("mostrarDespedida escribe el mensaje de fin")
    void mostrarDespedida() {
        pantalla.mostrarDespedida();
        assertEquals("Fin del programa." + NL, salida());
    }
}
