package com.example.application.views.nomina;

/**
 * Subclase concreta: Salario Base con auxilio de transporte.
 * Calcula el salario mensual sumando el auxilio de transporte al salario base.
 *
 * Atributo propio: auxilioTransporte
 * Entrada (valor): salario base mensual en COP
 * Resultado: salarioBase + auxilioTransporte
 */
public class NominaSalarioBase extends Nomina implements INomina {

    private double auxilioTransporte; // COP fijo mensual

    public NominaSalarioBase(double auxilioTransporte) {
        super("Salario con Auxilio de Transporte", "Ingresos");
        if (!Double.isFinite(auxilioTransporte) || auxilioTransporte < 0) {
            throw new IllegalArgumentException("El auxilio de transporte debe ser >= 0");
        }
        this.auxilioTransporte = auxilioTransporte;
    }

    public double getAuxilioTransporte() {
        return auxilioTransporte;
    }

    public void setAuxilioTransporte(double auxilioTransporte) {
        if (!Double.isFinite(auxilioTransporte) || auxilioTransporte < 0) {
            throw new IllegalArgumentException("El auxilio de transporte debe ser >= 0");
        }
        this.auxilioTransporte = auxilioTransporte;
    }

    @Override
    public double calcular(double salarioBase) {
        if (salarioBase <= 0) {
            throw new IllegalArgumentException("El salario base debe ser mayor a 0");
        }
        return salarioBase + auxilioTransporte;
    }
}
