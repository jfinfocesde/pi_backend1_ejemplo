package com.example.application.views.inicio;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

@PageTitle("Conversor Universal")
@Route("")
@Menu(order = 0, icon = LineAwesomeIconUrl.CALCULATOR_SOLID)
public class InicioView extends VerticalLayout {
    
    private CalculadoraConversores calculadora;
    private ComboBox<Conversor> selectorConversor;
    private NumberField campoValor;
    private Div resultadoDiv;
    private Paragraph descripcionConversor;
    
    public InicioView() {
        // Inicializar la calculadora de conversores
        calculadora = new CalculadoraConversores();
        
        // Configurar el layout principal
        setSizeFull();
        setPadding(true);
        setSpacing(true);
        setAlignItems(Alignment.CENTER);
        
        // Crear componentes de la interfaz
        crearTitulo();
        crearFormularioConversion();
        crearAreaResultado();
        
        // Configurar eventos
        configurarEventos();
    }
    
    private void crearTitulo() {
        H1 titulo = new H1("🔄 Conversor Universal");
        titulo.getStyle().set("color", "var(--lumo-primary-color)");
        titulo.getStyle().set("margin-bottom", "0");
        
        Paragraph subtitulo = new Paragraph("Aplicación de conversores utilizando POO en Java");
        subtitulo.getStyle().set("color", "var(--lumo-secondary-text-color)");
        subtitulo.getStyle().set("margin-top", "0");
        
        add(titulo, subtitulo);
    }
    
    private void crearFormularioConversion() {
        // Crear el contenedor del formulario
        VerticalLayout formulario = new VerticalLayout();
        formulario.setWidth("400px");
        formulario.setPadding(true);
        formulario.setSpacing(true);
        formulario.getStyle().set("border", "1px solid var(--lumo-contrast-20pct)");
        formulario.getStyle().set("border-radius", "var(--lumo-border-radius-m)");
        formulario.getStyle().set("background", "var(--lumo-base-color)");
        
        // Selector de tipo de conversor
        selectorConversor = new ComboBox<>("Tipo de Conversión");
        selectorConversor.setItems(calculadora.getConversores());
        selectorConversor.setItemLabelGenerator(Conversor::getNombre);
        selectorConversor.setWidth("100%");
        selectorConversor.setPlaceholder("Selecciona un tipo de conversión...");
        
        // Campo para ingresar el valor
        campoValor = new NumberField("Valor a convertir");
        campoValor.setWidth("100%");
        campoValor.setPlaceholder("Ingresa el valor...");
        campoValor.setMin(0);
        
        // Descripción del conversor seleccionado
        descripcionConversor = new Paragraph();
        descripcionConversor.getStyle().set("font-style", "italic");
        descripcionConversor.getStyle().set("color", "var(--lumo-secondary-text-color)");
        descripcionConversor.getStyle().set("margin", "0");
        descripcionConversor.setVisible(false);
        
        // Botón de conversión
        Button botonConvertir = new Button("Convertir");
        botonConvertir.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        botonConvertir.setWidth("100%");
        botonConvertir.addClickListener(e -> realizarConversion());
        
        formulario.add(selectorConversor, descripcionConversor, campoValor, botonConvertir);
        add(formulario);
    }
    
    private void crearAreaResultado() {
        resultadoDiv = new Div();
        resultadoDiv.setWidth("400px");
        resultadoDiv.getStyle().set("text-align", "center");
        resultadoDiv.getStyle().set("padding", "var(--lumo-space-m)");
        resultadoDiv.getStyle().set("border-radius", "var(--lumo-border-radius-m)");
        resultadoDiv.setVisible(false);
        
        add(resultadoDiv);
    }
    
    private void configurarEventos() {
        // Evento cuando se selecciona un conversor
        selectorConversor.addValueChangeListener(event -> {
            Conversor conversorSeleccionado = event.getValue();
            if (conversorSeleccionado != null) {
                descripcionConversor.setText(conversorSeleccionado.obtenerDescripcion());
                descripcionConversor.setVisible(true);
                campoValor.setLabel("Valor en " + conversorSeleccionado.getUnidadOrigen());
                campoValor.focus();
            } else {
                descripcionConversor.setVisible(false);
                campoValor.setLabel("Valor a convertir");
            }
        });
        
        // Evento para convertir al presionar Enter
        campoValor.addKeyPressListener(event -> {
            if (event.getKey().equals("Enter")) {
                realizarConversion();
            }
        });
    }
    
    private void realizarConversion() {
        try {
            // Validar que se haya seleccionado un conversor
            if (selectorConversor.getValue() == null) {
                mostrarNotificacion("Por favor selecciona un tipo de conversión", NotificationVariant.LUMO_ERROR);
                return;
            }
            
            // Validar que se haya ingresado un valor
            if (campoValor.getValue() == null) {
                mostrarNotificacion("Por favor ingresa un valor para convertir", NotificationVariant.LUMO_ERROR);
                return;
            }
            
            // Obtener el conversor seleccionado y el valor
            Conversor conversor = selectorConversor.getValue();
            double valor = campoValor.getValue();
            
            // Realizar la conversión
            double resultado = conversor.convertir(valor);
            
            // Mostrar el resultado
            mostrarResultado(valor, resultado, conversor);
            
        } catch (IllegalArgumentException e) {
            mostrarNotificacion("Error: " + e.getMessage(), NotificationVariant.LUMO_ERROR);
        } catch (Exception e) {
            mostrarNotificacion("Error inesperado durante la conversión", NotificationVariant.LUMO_ERROR);
        }
    }
    
    private void mostrarResultado(double valorOriginal, double resultado, Conversor conversor) {
        // Limpiar contenido anterior
        resultadoDiv.removeAll();
        
        // Crear elementos del resultado
        H3 tituloResultado = new H3("✅ Resultado");
        tituloResultado.getStyle().set("color", "var(--lumo-success-color)");
        tituloResultado.getStyle().set("margin", "0 0 var(--lumo-space-s) 0");
        
        Div conversion = new Div();
        conversion.getStyle().set("font-size", "var(--lumo-font-size-xl)");
        conversion.getStyle().set("font-weight", "bold");
        conversion.getStyle().set("color", "var(--lumo-primary-color)");
        conversion.setText(String.format("%.2f %s = %.2f %s", 
            valorOriginal, conversor.getUnidadOrigen(), 
            resultado, conversor.getUnidadDestino()));
        
        // Configurar estilos del área de resultado
        resultadoDiv.getStyle().set("background", "var(--lumo-success-color-10pct)");
        resultadoDiv.getStyle().set("border", "1px solid var(--lumo-success-color-50pct)");
        
        resultadoDiv.add(tituloResultado, conversion);
        resultadoDiv.setVisible(true);
        
        // Mostrar notificación de éxito
        mostrarNotificacion("Conversión realizada exitosamente", NotificationVariant.LUMO_SUCCESS);
    }
    
    private void mostrarNotificacion(String mensaje, NotificationVariant variante) {
        Notification notification = Notification.show(mensaje, 3000, Notification.Position.TOP_CENTER);
        notification.addThemeVariants(variante);
    }
}
