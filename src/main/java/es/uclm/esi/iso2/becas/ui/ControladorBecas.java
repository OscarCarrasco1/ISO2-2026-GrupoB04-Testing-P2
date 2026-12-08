package es.uclm.esi.iso2.becas.ui;

import java.math.BigDecimal;

import es.uclm.esi.iso2.becas.dominio.Estudiante;
import es.uclm.esi.iso2.becas.dominio.EvaluadorBecas;
import es.uclm.esi.iso2.becas.dominio.TipoBeca;
import es.uclm.esi.iso2.becas.excepciones.EstudianteInvalidoException;

/**
 * Une la interfaz de usuario con la lógica de dominio: pide los datos,
 * construye el {@link Estudiante}, lo evalúa y muestra el resultado.
 */
public class ControladorBecas {

    private final LectorConsola lector;
    private final PantallaConsola pantalla;
    private final EvaluadorBecas evaluador;

    public ControladorBecas(LectorConsola lector, PantallaConsola pantalla, EvaluadorBecas evaluador) {
        this.lector = lector;
        this.pantalla = pantalla;
        this.evaluador = evaluador;
    }

    /** Bucle principal: evalúa estudiantes hasta que el usuario decide salir. */
    public void ejecutar() {
        pantalla.mostrarBienvenida();
        try {
            do {
                evaluarUnEstudiante();
            } while (lector.leerSiNo("¿Evaluar otro estudiante? (s/n): "));
        } catch (FinDeEntradaException e) {
            // El usuario ha cerrado la entrada: se termina sin error.
        }
        pantalla.mostrarDespedida();
    }

    /** Pide los datos de un estudiante y muestra la beca que le corresponde. */
    void evaluarUnEstudiante() {
        try {
            Estudiante estudiante = leerEstudiante();
            TipoBeca beca = evaluador.evaluar(estudiante);
            pantalla.mostrarResultado(beca);
        } catch (EstudianteInvalidoException e) {
            pantalla.mostrarError(e.getMessage());
        }
    }

    private Estudiante leerEstudiante() {
        double nota = lector.leerDecimal("Nota media (0-10): ");
        BigDecimal renta = lector.leerImporte("Renta familiar (EUR): ");
        double distancia = lector.leerDecimal("Distancia al campus (km): ");
        int discapacidad = lector.leerEntero("Grado de discapacidad (%): ");
        int hermanos = lector.leerEntero("Número de hermanos: ");
        return new Estudiante(nota, renta, distancia, discapacidad, hermanos);
    }
}
