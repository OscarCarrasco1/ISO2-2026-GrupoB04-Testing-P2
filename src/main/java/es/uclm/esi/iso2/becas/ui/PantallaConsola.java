package es.uclm.esi.iso2.becas.ui;

import java.io.PrintStream;

import es.uclm.esi.iso2.becas.dominio.TipoBeca;

/**
 * Escribe en pantalla los mensajes del programa.
 */
public class PantallaConsola {

    private final PrintStream salida;

    public PantallaConsola(PrintStream salida) {
        this.salida = salida;
    }

    public void mostrarBienvenida() {
        salida.println("=== Asignación de becas universitarias ===");
    }

    public void mostrarResultado(TipoBeca beca) {
        salida.println("Beca asignada: " + beca);
    }

    public void mostrarError(String mensaje) {
        salida.println("Error: " + mensaje);
    }

    public void mostrarDespedida() {
        salida.println("Fin del programa.");
    }
}
