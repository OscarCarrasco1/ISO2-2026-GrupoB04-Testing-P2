package es.uclm.esi.iso2.becas.ui;

import java.io.InputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Lee datos del teclado. Solo comprueba que el texto sea un número con el
 * formato adecuado; los rangos de negocio los valida {@code Estudiante}.
 *
 * <p>Admite tanto coma como punto como separador decimal ("8,5" o "8.5").
 * Si el texto no es un número válido, avisa y vuelve a preguntar.</p>
 */
public class LectorConsola {

    private final Scanner scanner;
    private final PrintStream salida;

    /**
     * @param entrada flujo de entrada (normalmente {@code System.in})
     * @param salida  flujo donde se escriben las preguntas (normalmente {@code System.out})
     */
    public LectorConsola(InputStream entrada, PrintStream salida) {
        this.scanner = new Scanner(entrada, StandardCharsets.UTF_8);
        this.salida = salida;
    }

    /** Lee un número decimal (nota, distancia). */
    public double leerDecimal(String pregunta) {
        while (true) {
            String texto = leerLinea(pregunta);
            try {
                return Double.parseDouble(normalizar(texto));
            } catch (NumberFormatException e) {
                salida.println("  Valor no válido: introduce un número (ej. 7,5).");
            }
        }
    }

    /** Lee un importe en euros (renta). */
    public BigDecimal leerImporte(String pregunta) {
        while (true) {
            String texto = leerLinea(pregunta);
            try {
                return new BigDecimal(normalizar(texto));
            } catch (NumberFormatException e) {
                salida.println("  Valor no válido: introduce un importe (ej. 18500,50).");
            }
        }
    }

    /** Lee un número entero (discapacidad, hermanos). */
    public int leerEntero(String pregunta) {
        while (true) {
            String texto = leerLinea(pregunta);
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                salida.println("  Valor no válido: introduce un número entero (ej. 2).");
            }
        }
    }

    /** Pregunta sí/no; devuelve {@code true} si la respuesta empieza por 's'. */
    public boolean leerSiNo(String pregunta) {
        String texto = leerLinea(pregunta).trim().toLowerCase();
        return texto.startsWith("s");
    }

    private String leerLinea(String pregunta) {
        salida.print(pregunta);
        salida.flush();
        if (!scanner.hasNextLine()) {
            throw new FinDeEntradaException();
        }
        return scanner.nextLine();
    }

    private static String normalizar(String texto) {
        return texto.trim().replace(',', '.');
    }
}
