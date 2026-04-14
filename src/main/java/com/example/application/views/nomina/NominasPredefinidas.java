package com.example.application.views.nomina;

import java.util.List;

/**
 * Catálogo / repositorio de cálculos de nómina predefinidos.
 * Devuelve una lista INMUTABLE (List.of).
 * No se puede instanciar.
 */
public final class NominasPredefinidas {

    private NominasPredefinidas() {
        // Clase utilitaria — no se instancia
    }

    public static List<INomina> todas() {
        return List.of(
            // Salario mínimo 2024 + auxilio de transporte (~$162.000 COP)
            new NominaSalarioBase(162_000),

            // Deducciones legales Colombia: salud 4% + pensión 4%
            new NominaDeduccion(0.04, 0.04),

            // Bonificación del 10% por desempeño
            new NominaBonificacion(0.10),

            // Horas extras diurnas: valor hora ~$8.500 + 25% recargo
            new NominaHorasExtras(8_500, 0.25)
        );
    }
}
