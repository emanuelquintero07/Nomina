package com.example.application.views.nomina;

/**
 * Subclase concreta: Pago de Horas Extras.
 * Calcula el valor total a pagar por horas extras trabajadas.
 *
 * Atributos propios: valorHoraBase, recargoExtra
 * Entrada (valor): número de horas extras trabajadas
 * Resultado: horas * valorHoraBase * (1 + recargoExtra)
 */
public class NominaHorasExtras extends Nomina implements INomina {

    private double valorHoraBase; // COP por hora ordinaria
    private double recargoExtra;  // recargo adicional, ej: 0.25 = 25%

    public NominaHorasExtras(double valorHoraBase, double recargoExtra) {
        super("Horas Extras", "Recargos");
        if (!Double.isFinite(valorHoraBase) || valorHoraBase <= 0) {
            throw new IllegalArgumentException("El valor por hora debe ser mayor a 0");
        }
        if (!Double.isFinite(recargoExtra) || recargoExtra < 0) {
            throw new IllegalArgumentException("El recargo extra debe ser >= 0");
        }
        this.valorHoraBase = valorHoraBase;
        this.recargoExtra = recargoExtra;
    }

    public double getValorHoraBase() { return valorHoraBase; }
    public double getRecargoExtra() { return recargoExtra; }

    public void setValorHoraBase(double v) {
        if (!Double.isFinite(v) || v <= 0)
            throw new IllegalArgumentException("El valor por hora debe ser mayor a 0");
        this.valorHoraBase = v;
    }

    public void setRecargoExtra(double r) {
        if (!Double.isFinite(r) || r < 0)
            throw new IllegalArgumentException("El recargo extra debe ser >= 0");
        this.recargoExtra = r;
    }

    @Override
    public double calcular(double horasExtras) {
        if (horasExtras <= 0) {
            throw new IllegalArgumentException("El número de horas extras debe ser mayor a 0");
        }
        return horasExtras * valorHoraBase * (1 + recargoExtra);
    }
}
