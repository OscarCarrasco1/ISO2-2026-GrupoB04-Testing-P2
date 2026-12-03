package es.uclm.esi.iso2.becas;

import es.uclm.esi.iso2.becas.dominio.EvaluadorBecas;
import es.uclm.esi.iso2.becas.dominio.EvaluadorBecasEstandar;
import es.uclm.esi.iso2.becas.ui.ControladorBecas;
import es.uclm.esi.iso2.becas.ui.LectorConsola;
import es.uclm.esi.iso2.becas.ui.PantallaConsola;

/**
 * Punto de entrada: crea las piezas y arranca el programa por consola.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        EvaluadorBecas evaluador = new EvaluadorBecasEstandar();
        LectorConsola lector = new LectorConsola(System.in, System.out);
        PantallaConsola pantalla = new PantallaConsola(System.out);
        new ControladorBecas(lector, pantalla, evaluador).ejecutar();
    }
}
