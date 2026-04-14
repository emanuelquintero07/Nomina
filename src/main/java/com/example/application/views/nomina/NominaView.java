package com.example.application.views.nomina;

import com.example.application.views.MainLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

import java.util.ArrayList;
import java.util.List;

@PageTitle("Nómina")
@Route(value = "nomina", layout = MainLayout.class)
@Menu(order = 1, icon = LineAwesomeIconUrl.FILE)
public class NominaView extends VerticalLayout {

    private final List<INomina> calculos;
    private final ComboBox<INomina> selector;
    private final NumberField valor;
    private final Span resultado;
    private final Button botonCalcular;

    public NominaView() {
        this.calculos = new ArrayList<>(NominasPredefinidas.todas());

        H2 titulo = new H2("Calculadora de Nómina");

        // ── ComboBox para seleccionar el tipo de cálculo ─────────────────────
        selector = new ComboBox<>("Tipo de cálculo");
        selector.setItems(calculos);
        selector.setItemLabelGenerator(INomina::etiqueta);

        // ── NumberField para ingresar el valor ───────────────────────────────
        valor = new NumberField("Valor");
        valor.setClearButtonVisible(true);
        valor.setStep(1000);
        valor.setMin(0);

        resultado = new Span();
        botonCalcular = new Button("Calcular", event -> calcular());

        // Al cambiar la selección, actualiza la etiqueta del campo
        selector.addValueChangeListener(event -> {
            INomina seleccionado = event.getValue();
            if (seleccionado == null) return;

            switch (seleccionado.categoria()) {
                case "Recargos"   -> valor.setLabel("Número de horas extras");
                case "Descuentos" -> valor.setLabel("Salario bruto mensual (COP)");
                case "Beneficios" -> valor.setLabel("Salario base mensual (COP)");
                default           -> valor.setLabel("Salario base mensual (COP)");
            }
            resultado.setText("");
        });

        // Selecciona el primero por defecto (igual que el ejemplo)
        if (!calculos.isEmpty()) {
            selector.setValue(calculos.get(0));
        }

        add(titulo, selector, valor, botonCalcular, resultado);
        setSpacing(true);
        setPadding(true);
    }

    private void calcular() {
        INomina calculo = selector.getValue();
        Double v = valor.getValue();

        if (calculo == null) {
            Notification.show("⚠️ Selecciona un tipo de cálculo");
            return;
        }
        if (v == null || v <= 0) {
            Notification.show("⚠️ Ingresa un valor mayor a 0");
            return;
        }

        try {
            double r = calculo.calcular(v);

            // Usa formatearResultado() heredado de Nomina (clase padre)
            String resultadoFormateado;
            if (calculo instanceof Nomina n) {
                resultadoFormateado = n.formatearResultado(r);
            } else {
                resultadoFormateado = String.format("$ %,.2f COP", r);
            }

            resultado.setText("✅ " + calculo.nombre() + ": " + resultadoFormateado);

        } catch (IllegalArgumentException e) {
            Notification.show("❌ Error: " + e.getMessage());
        }
    }
}
