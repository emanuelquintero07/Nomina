package com.example.application.views.nomina;

import java.text.DecimalFormat;
import java.util.Objects;

/**
 * Clase padre ABSTRACTA que representa un cálculo genérico de nómina.
 * Tiene encapsulación (atributos privados + getters/setters con validación).
 * NO implementa INomina — eso lo hacen las subclases.
 */
public abstract class Nomina {

    private String nombre;
    private String categoria;

    protected Nomina(String nombre, String categoria) {
        setNombre(nombre);
        setCategoria(categoria);
    }

    // ── Métodos delegados a getters ──────────────────────────────────────────

    public String nombre() {
        return getNombre();
    }

    public String categoria() {
        return getCategoria();
    }

    // ── Getters y Setters con validación ─────────────────────────────────────

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarTexto(nombre, "nombre");
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = validarTexto(categoria, "categoria");
    }

    // ── Comportamiento común reutilizable ────────────────────────────────────

    /**
     * Formatea un resultado en pesos colombianos.
     */
    public String formatearResultado(double resultado) {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return "$ " + df.format(resultado) + " COP";
    }

    @Override
    public String toString() {
        return nombre() + " [" + categoria() + "]";
    }

    // ── Validación interna ───────────────────────────────────────────────────

    private static String validarTexto(String valor, String campo) {
        String v = Objects.requireNonNull(valor, campo + " no puede ser null").trim();
        if (v.isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío");
        }
        return v;
    }
}
