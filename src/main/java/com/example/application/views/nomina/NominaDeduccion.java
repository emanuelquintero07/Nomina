package com.example.application.views.nomina;

/**
 * Subclase concreta: Deducciones de nómina (salud + pensión).
 * Calcula el total descontado al salario bruto.
 *
 * Atributos propios: porcentajeSalud, porcentajePension
 * Entrada (valor): salario bruto mensual en COP
 * Resultado: valor total a descontar
 */
public class NominaDeduccion extends Nomina implements INomina {

    private double porcentajeSalud;   // ej: 0.04 = 4%
    private double porcentajePension; // ej: 0.04 = 4%

    public NominaDeduccion(double porcentajeSalud, double porcentajePension) {
        super("Deducciones (Salud + Pensión)", "Descuentos");
        validarPorcentaje(porcentajeSalud, "porcentajeSalud");
        validarPorcentaje(porcentajePension, "porcentajePension");
        this.porcentajeSalud = porcentajeSalud;
        this.porcentajePension = porcentajePension;
    }

    public double getPorcentajeSalud() { return porcentajeSalud; }
    public double getPorcentajePension() { return porcentajePension; }

    public void setPorcentajeSalud(double p) {
        validarPorcentaje(p, "porcentajeSalud");
        this.porcentajeSalud = p;
    }

    public void setPorcentajePension(double p) {
        validarPorcentaje(p, "porcentajePension");
        this.porcentajePension = p;
    }

    @Override
    public double calcular(double salarioBruto) {
        if (salarioBruto <= 0) {
            throw new IllegalArgumentException("El salario bruto debe ser mayor a 0");
        }
        return salarioBruto * (porcentajeSalud + porcentajePension);
    }

    private static void validarPorcentaje(double valor, String campo) {
        if (!Double.isFinite(valor) || valor < 0 || valor > 1) {
            throw new IllegalArgumentException(campo + " debe estar entre 0 y 1");
        }
    }
}
