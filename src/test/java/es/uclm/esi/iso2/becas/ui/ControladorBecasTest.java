package es.uclm.esi.iso2.becas.ui;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import es.uclm.esi.iso2.becas.dominio.EvaluadorBecasEstandar;

/**
 * Pruebas de ControladorBecas: integración de la interfaz de consola con el evaluador de becas,
 * manejo de errores de validación, repetición del bucle y fin de entrada.
 * Paso 3 realizado por la pareja 1.
 */
class ControladorBecasTest {

    private ByteArrayOutputStream buffer;

    private ControladorBecas controladorCon(String teclado) {
        buffer = new ByteArrayOutputStream();
        PrintStream salida = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        LectorConsola lector = new LectorConsola(
                new ByteArrayInputStream(teclado.getBytes(StandardCharsets.UTF_8)), salida);
        PantallaConsola pantalla = new PantallaConsola(salida);
        return new ControladorBecas(lector, pantalla, new EvaluadorBecasEstandar());
    }

    private String salida() {
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("ejecutar evalúa un estudiante válido, repite con 's', muestra error con dato inválido y sale con 'n'")
    void ejecutarFlujoCompleto() {
        String teclado = String.join("\n",
                "8,7",      // nota válida -> EXCELENCIA
                "24500",    // renta
                "15",       // distancia
                "0",        // discapacidad
                "1",        // hermanos
                "s",        // evaluar otro
                "15",       // nota inválida -> NotaInvalidaException
                "10000",    // renta
                "10",       // distancia
                "0",        // discapacidad
                "0",        // hermanos
                "n") + "\n";

        controladorCon(teclado).ejecutar();
        String s = salida();
        assertTrue(s.contains("=== Asignación de becas universitarias ==="), s);
        assertTrue(s.contains("Beca asignada: Beca de Excelencia"), s);
        assertTrue(s.contains("Error: La nota media debe estar entre 0 y 10"), s);
        assertTrue(s.trim().endsWith("Fin del programa."), s);
    }

    @Test
    @DisplayName("ejecutar termina limpiamente cuando se agota la entrada (FinDeEntradaException)")
    void ejecutarFinDeEntrada() {
        controladorCon("").ejecutar();
        String s = salida();
        assertTrue(s.contains("=== Asignación de becas universitarias ==="), s);
        assertTrue(s.trim().endsWith("Fin del programa."), s);
    }

    @Test
    @DisplayName("evaluarUnEstudiante muestra el resultado para datos válidos y el error para datos inválidos")
    void evaluarUnEstudianteDirecto() {
        String valido = String.join("\n", "7,0", "19999,99", "51", "0", "1") + "\n";
        controladorCon(valido).evaluarUnEstudiante();
        assertTrue(salida().contains("Beca asignada: Beca de Residencia"), salida());

        String invalido = String.join("\n", "7,0", "10000", "20", "150", "1") + "\n";
        controladorCon(invalido).evaluarUnEstudiante();
        assertTrue(salida().contains("Error: El grado de discapacidad debe estar entre 0 y 100"), salida());
    }
}
