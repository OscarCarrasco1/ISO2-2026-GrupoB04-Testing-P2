package es.uclm.esi.iso2.becas.excepciones;

/**
 * Se lanza cuando la renta familiar, la distancia al campus o el número de
 * hermanos es negativo (o, en el caso de la distancia, no es un número finito).
 */
public class DatoNegativoException extends EstudianteInvalidoException {

    private static final long serialVersionUID = 1L;

    public DatoNegativoException(String campo, Object valor) {
        super("El campo '" + campo + "' debe ser mayor o igual que 0 (valor recibido: " + valor + ")");
    }
}
