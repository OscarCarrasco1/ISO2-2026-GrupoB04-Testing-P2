package es.uclm.esi.iso2.becas;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Prueba de humo de Main: arranca el programa, evalúa un estudiante y sale con 'n'.
 * Paso 3 realizado por la pareja 1.
 */
class MainTest {

    @Test
    @DisplayName("Main arranca, evalúa un estudiante y termina al responder 'n'")
    void arrancaEvaluaYTermina() {
        InputStream entradaOriginal = System.in;
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        String entrada = String.join("\n", "8,7", "24500", "15", "0", "1", "n") + "\n";
        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            Main.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(salidaOriginal);
        }
        String s = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(s.contains("=== Asignación de becas universitarias ==="), s);
        assertTrue(s.contains("Beca asignada: Beca de Excelencia"), s);
        assertTrue(s.trim().endsWith("Fin del programa."), s);
    }
}
