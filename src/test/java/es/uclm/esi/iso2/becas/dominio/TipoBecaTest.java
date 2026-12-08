package es.uclm.esi.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * Pruebas del enum TipoBeca (nombre, descripción y formato toString).
 * Paso 3 realizado por la pareja 1.
 */
class TipoBecaTest {

    @ParameterizedTest
    @EnumSource(TipoBeca.class)
    @DisplayName("Cada tipo de beca tiene nombre, descripción y toString consistente")
    void formatoDeCadaTipo(TipoBeca tipo) {
        assertFalse(tipo.getNombre().isBlank());
        assertFalse(tipo.getDescripcion().isBlank());
        assertEquals(tipo.getNombre() + " (" + tipo.getDescripcion() + ")", tipo.toString());
    }

    @Test
    @DisplayName("Existen los cinco tipos de beca esperados")
    void valoresEsperados() {
        assertEquals(5, TipoBeca.values().length);
        assertEquals("Beca de Excelencia", TipoBeca.EXCELENCIA.getNombre());
        assertEquals("Beca de Residencia", TipoBeca.RESIDENCIA.getNombre());
        assertEquals("Beca de Inclusión", TipoBeca.INCLUSION.getNombre());
        assertEquals("Beca de Familia Numerosa", TipoBeca.FAMILIA_NUMEROSA.getNombre());
        assertEquals("Sin beca", TipoBeca.SIN_BECA.getNombre());
    }
}
