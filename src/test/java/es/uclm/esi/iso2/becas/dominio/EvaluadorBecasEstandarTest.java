package es.uclm.esi.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Pruebas de la unidad U2 (EvaluadorBecasEstandar.evaluar).
 * Incluye los conjuntos de los apartados 6 (each use), 7 (pairwise a mano y anexo completo de 143 casos),
 * 8 (cobertura de decisiones) y 9 (cobertura MC/DC) del documento ISO2-2026-GrupoB04-Testing-P2.pdf
 * de la pareja 3. Paso 3 realizado por la pareja 1.
 */
class EvaluadorBecasEstandarTest {

    private final EvaluadorBecas evaluador = new EvaluadorBecasEstandar();

    private void comprobarDouble(double nota, double renta, double distancia,
                                 int discapacidad, int hermanos, TipoBeca esperado) {
        Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
        assertEquals(esperado, evaluador.evaluar(estudiante));
    }

    // ---------- Apartado 6: each use (casos válidos EU01-EU13 y nulo EU34) ----------

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5} -> {6}")
    @DisplayName("Each use (EU01-EU13)")
    @CsvSource({
        "EU01, 0,     45000,    0,     0,   0,          SIN_BECA",
        "EU02, 2.5,   30000,    25,    15,  1,          SIN_BECA",
        "EU03, 4.99,  7500,     50,    100, 5,          SIN_BECA",
        "EU04, 5,     14999.99, 120,   0,   3,          FAMILIA_NUMEROSA",
        "EU05, 5.75,  0,        25,    33,  2147483647, INCLUSION",
        "EU06, 6.49,  19999.99, 120,   32,  2,          SIN_BECA",
        "EU07, 6.5,   17500,    50.01, 15,  0,          RESIDENCIA",
        "EU08, 7.5,   20000,    120,   0,   1,          SIN_BECA",
        "EU09, 8.45,  15000,    50.01, 65,  2,          RESIDENCIA",
        "EU10, 8.49,  25000,    0,     32,  5,          SIN_BECA",
        "EU11, 8.5,   29999.99, 25,    100, 3,          EXCELENCIA",
        "EU12, 9.25,  30000,    120,   15,  0,          SIN_BECA",
        "EU13, 10,    7500,     0,     33,  5,          EXCELENCIA"
    })
    void eachUse(String caso, double nota, double renta, double distancia,
                 int discapacidad, int hermanos, TipoBeca esperado) {
        comprobarDouble(nota, renta, distancia, discapacidad, hermanos, esperado);
    }

    @Test
    @DisplayName("EU34 / DC01 / MC25: evaluar(null) lanza IllegalArgumentException")
    void estudianteNulo() {
        assertThrows(IllegalArgumentException.class, () -> evaluador.evaluar(null));
    }

    // ---------- Apartado 7: pairwise a mano sobre clases válidas (PW01-PW16) ----------

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5} -> {6}")
    @DisplayName("Pairwise a mano (PW01-PW16)")
    @CsvSource({
        "PW01, 2.5,  7500,  25,  15, 1, SIN_BECA",
        "PW02, 2.5,  17500, 120, 65, 5, SIN_BECA",
        "PW03, 2.5,  25000, 25,  65, 1, SIN_BECA",
        "PW04, 2.5,  45000, 25,  15, 5, SIN_BECA",
        "PW05, 5.75, 7500,  120, 15, 5, FAMILIA_NUMEROSA",
        "PW06, 5.75, 17500, 25,  15, 1, SIN_BECA",
        "PW07, 5.75, 25000, 120, 15, 5, SIN_BECA",
        "PW08, 5.75, 45000, 120, 65, 1, INCLUSION",
        "PW09, 7.5,  7500,  25,  65, 5, INCLUSION",
        "PW10, 7.5,  17500, 120, 15, 1, RESIDENCIA",
        "PW11, 7.5,  25000, 25,  15, 1, SIN_BECA",
        "PW12, 7.5,  45000, 25,  15, 1, SIN_BECA",
        "PW13, 9.25, 7500,  25,  15, 1, EXCELENCIA",
        "PW14, 9.25, 17500, 120, 65, 5, EXCELENCIA",
        "PW15, 9.25, 25000, 25,  15, 1, EXCELENCIA",
        "PW16, 9.25, 45000, 25,  15, 1, SIN_BECA"
    })
    void pairwiseClasesValidas(String caso, double nota, double renta, double distancia,
                               int discapacidad, int hermanos, TipoBeca esperado) {
        comprobarDouble(nota, renta, distancia, discapacidad, hermanos, esperado);
    }

    // ---------- Apartado 7 (anexo): pairwise completo de 41 valores válidos (PC001-PC143) ----------

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5} -> {6}")
    @DisplayName("Pairwise completo CSV (PC001-PC143)")
    @CsvFileSource(files = "pairwise_completo_becas.csv", delimiter = ';', numLinesToSkip = 1)
    void pairwiseCompletoCsv(String caso, String nota, String renta, String distancia,
                             int discapacidad, int hermanos, TipoBeca esperado) {
        double notaVal = Double.parseDouble(nota.replace(',', '.'));
        BigDecimal rentaVal = new BigDecimal(renta.replace(',', '.'));
        double distanciaVal = Double.parseDouble(distancia.replace(',', '.'));
        Estudiante estudiante = new Estudiante(notaVal, rentaVal, distanciaVal, discapacidad, hermanos);
        assertEquals(esperado, evaluador.evaluar(estudiante));
    }

    // ---------- Apartado 8: cobertura de decisiones en evaluar (DC02-DC06) ----------

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5} -> {6}")
    @DisplayName("Cobertura de decisiones (DC02-DC06)")
    @CsvSource({
        "DC02, 9.25, 7500,  25,  15, 1, EXCELENCIA",
        "DC03, 7.5,  17500, 120, 15, 1, RESIDENCIA",
        "DC04, 5.75, 45000, 25,  65, 1, INCLUSION",
        "DC05, 5.75, 7500,  25,  15, 5, FAMILIA_NUMEROSA",
        "DC06, 2.5,  7500,  25,  15, 1, SIN_BECA"
    })
    void coberturaDecisiones(String caso, double nota, double renta, double distancia,
                             int discapacidad, int hermanos, TipoBeca esperado) {
        comprobarDouble(nota, renta, distancia, discapacidad, hermanos, esperado);
    }

    // ---------- Apartado 9: cobertura MC/DC en evaluar (MC01-MC14) ----------

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, disc={4}, herm={5} -> {6}")
    @DisplayName("Cobertura MC/DC (MC01-MC14)")
    @CsvSource({
        "MC01, 9.25, 7500,  25,  15, 1, EXCELENCIA",
        "MC02, 7.5,  7500,  25,  15, 1, SIN_BECA",
        "MC03, 9.25, 45000, 25,  15, 1, SIN_BECA",
        "MC04, 7.5,  17500, 120, 15, 1, RESIDENCIA",
        "MC05, 2.5,  17500, 120, 15, 1, SIN_BECA",
        "MC06, 7.5,  25000, 120, 15, 1, SIN_BECA",
        "MC07, 7.5,  17500, 25,  15, 1, SIN_BECA",
        "MC08, 5.75, 45000, 25,  65, 1, INCLUSION",
        "MC09, 5.75, 45000, 25,  15, 1, SIN_BECA",
        "MC10, 2.5,  45000, 25,  65, 1, SIN_BECA",
        "MC11, 5.75, 7500,  25,  15, 5, FAMILIA_NUMEROSA",
        "MC12, 2.5,  7500,  25,  15, 5, SIN_BECA",
        "MC13, 5.75, 17500, 25,  15, 5, SIN_BECA",
        "MC14, 5.75, 7500,  25,  15, 1, SIN_BECA"
    })
    void coberturaMcdc(String caso, double nota, double renta, double distancia,
                       int discapacidad, int hermanos, TipoBeca esperado) {
        comprobarDouble(nota, renta, distancia, discapacidad, hermanos, esperado);
    }
}
