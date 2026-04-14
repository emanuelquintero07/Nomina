package com.example.application.views.nomina;

/**
 * Interfaz que define el contrato común para todos los cálculos de nómina.
 * Las subclases concretas deben implementar esta interfaz.
 */
public interface INomina {

    String nombre();

    String categoria();

    double calcular(double valor);

    default String etiqueta() {
        return nombre() + " [" + categoria() + "]";
    }
}
