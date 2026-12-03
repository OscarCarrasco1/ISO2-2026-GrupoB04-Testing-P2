package es.uclm.esi.iso2.becas.dominio;

/**
 * Tipos de beca que se pueden conceder a un estudiante.
 */
public enum TipoBeca {

    EXCELENCIA("Beca de Excelencia", "exención total de tasas + dotación de 1.000 EUR"),
    RESIDENCIA("Beca de Residencia", "exención total de tasas + ayuda de alojamiento"),
    INCLUSION("Beca de Inclusión", "exención total de tasas + dotación de apoyo tecnológico"),
    FAMILIA_NUMEROSA("Beca de Familia Numerosa", "exención total de tasas"),
    SIN_BECA("Sin beca", "no cumple los requisitos de ninguna beca");

    private final String nombre;
    private final String descripcion;

    TipoBeca(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return nombre + " (" + descripcion + ")";
    }
}
