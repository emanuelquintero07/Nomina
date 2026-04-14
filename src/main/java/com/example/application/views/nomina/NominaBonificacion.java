package com.example.application.views.nomina;

/**
 * Subclase concreta: Bonificación por desempeño.
 * Calcula el bono aplicado al salario base según el porcentaje de desempeño.
 *
 * Atributo propio: porcentajeBono
 * Entrada (valor): salario base mensual en COP
 * Resultado: valor del bono (salarioBase * porcentajeBono)
 */
public class NominaBonificacion extends Nomina implements INomina {

    private double porcentajeBono; // ej: 0.10 = 10%

    public NominaBonificacion(double porcentajeBono) {
        super("Bonificación por Desempeño", "Beneficios");
        if (!Double.isFinite(porcentajeBono) || porcentajeBono < 0 || porcentajeBono > 2) {
            throw new IllegalArgumentException("El porcentaje de bono debe estar entre 0 y 2 (0% - 200%)");
        }
        this.porcentajeBono = porcentajeBono;
    }

    public double getPorcentajeBono() { return porcentajeBono; }

    public void setPorcentajeBono(double porcentajeBono) {
        if (!Double.isFinite(porcentajeBono) || porcentajeBono < 0 || porcentajeBono > 2) {
            throw new IllegalArgumentException("El porcentaje de bono debe estar entre 0 y 2");
        }
        this.porcentajeBono = porcentajeBono;
    }

    @Override
    public double calcular(double salarioBase) {
        if (salarioBase <= 0) {
            throw new IllegalArgumentException("El salario base debe ser mayor a 0");
        }
        return salarioBase * porcentajeBono;
    }
}
