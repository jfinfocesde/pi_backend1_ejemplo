# 🏗️ Arquitectura y Estructura del Código

## Introducción

Este documento explica la arquitectura del proyecto Conversor Universal, las decisiones de diseño tomadas y cómo se organiza el código para maximizar la mantenibilidad, extensibilidad y claridad.

## 📐 Arquitectura General

### Patrón de Diseño Principal: Template Method + Strategy

Nuestra aplicación combina dos patrones de diseño:

1. **Template Method**: La clase abstracta `Conversor` define el esquema general
2. **Strategy**: Cada conversor específico implementa su propia estrategia de conversión

```
┌─────────────────────────────────────────────────────────────┐
│                    InicioView (UI)                          │
│                 ┌─────────────────┐                        │
│                 │ Vaadin Components│                        │
│                 └─────────┬───────┘                        │
└───────────────────────────┼─────────────────────────────────┘
                            │
┌───────────────────────────┼─────────────────────────────────┐
│              CalculadoraConversores                         │
│                           │                                 │
│    ┌─────────────────────┼─────────────────────┐           │
│    │                     ▼                     │           │
│    │            List<Conversor>                │           │
│    └─────────────────────┬─────────────────────┘           │
└──────────────────────────┼─────────────────────────────────┘
                           │
┌──────────────────────────┼─────────────────────────────────┐
│                 Conversor (Abstract)                       │
│                          │                                 │
│  ┌──────────────────────┼──────────────────────┐          │
│  │                      ▼                      │          │
│  │        abstract double convertir()          │          │
│  │        String obtenerDescripcion()          │          │
│  │        boolean esValorValido()              │          │
│  └─────────────────────┬──────────────────────┘          │
└────────────────────────┼─────────────────────────────────┘
                         │
        ┌────────────────┼────────────────┐
        │                │                │
        ▼                ▼                ▼
┌─────────────┐ ┌─────────────┐ ┌─────────────┐
│ConversorTemp│ │ConversorLong│ │ConversorPeso│ ...
│             │ │             │ │             │
│ convertir() │ │ convertir() │ │ convertir() │
└─────────────┘ └─────────────┘ └─────────────┘
```

## 📁 Estructura de Archivos

### Organización del Código

```
src/main/java/com/example/application/views/inicio/
├── Conversor.java                 # 🏛️ Clase abstracta base
├── ConversorTemperatura.java      # 🌡️ Implementación específica
├── ConversorLongitud.java         # 📏 Implementación específica
├── ConversorPeso.java             # ⚖️ Implementación específica
├── ConversorMoneda.java           # 💰 Implementación específica
├── CalculadoraConversores.java    # 🧮 Gestor de conversores
└── InicioView.java                # 🖥️ Interfaz de usuario
```

### Responsabilidades de Cada Archivo

| Archivo | Responsabilidad | Principios POO |
|---------|----------------|----------------|
| `Conversor.java` | Define la estructura común y comportamiento base | Abstracción, Encapsulación |
| `ConversorXXX.java` | Implementa conversión específica | Herencia, Polimorfismo |
| `CalculadoraConversores.java` | Gestiona la colección de conversores | Encapsulación, Polimorfismo |
| `InicioView.java` | Maneja la interfaz de usuario | Encapsulación |

## 🎯 Decisiones de Diseño

### 1. ¿Por qué una Clase Abstracta en lugar de una Interfaz?

**Decisión**: Usar `abstract class Conversor`

**Razones**:
- ✅ Permite compartir código común (atributos, métodos concretos)
- ✅ Proporciona implementación base para validación
- ✅ Establece un "contrato" más rico que una interfaz simple

```java
// ✅ BUENO: Clase abstracta con código compartido
public abstract class Conversor {
    private String nombre;  // Código compartido
    
    protected boolean esValorValido(double valor) {  // Método común
        return !Double.isNaN(valor) && Double.isFinite(valor);
    }
    
    public abstract double convertir(double valor);  // Contrato
}

// ❌ ALTERNATIVA: Solo interfaz (menos funcionalidad)
public interface IConversor {
    double convertir(double valor);  // Solo contrato
    // No puede tener código compartido
}
```

### 2. ¿Por qué Usar una Lista en lugar de un Map?

**Decisión**: `List<Conversor> conversores`

**Razones**:
- ✅ Simplicidad: orden natural para la UI
- ✅ Polimorfismo: todos los elementos son del mismo tipo base
- ✅ Extensibilidad: fácil agregar nuevos conversores

```java
// ✅ BUENO: Lista polimórfica
public class CalculadoraConversores {
    private List<Conversor> conversores = new ArrayList<>();
    
    public double realizarConversion(int indice, double valor) {
        return conversores.get(indice).convertir(valor);  // Polimorfismo
    }
}
```

### 3. ¿Por qué Validación en Cada Conversor?

**Decisión**: Validación específica en cada `convertir()`

**Razones**:
- ✅ Cada conversor tiene reglas específicas
- ✅ Encapsulación: cada clase maneja sus propias reglas
- ✅ Flexibilidad: diferentes tipos de validación

```java
// Temperatura: no puede ser menor al cero absoluto
if (celsius < -273.15) {
    throw new IllegalArgumentException("Temperatura menor al cero absoluto");
}

// Peso/Longitud: no puede ser negativo
if (metros < 0) {
    throw new IllegalArgumentException("La longitud no puede ser negativa");
}
```

## 🔧 Patrones de Diseño Implementados

### 1. Template Method Pattern

**Ubicación**: Clase `Conversor`

**Implementación**:
```java
public abstract class Conversor {
    // Template method - define el algoritmo general
    public final String procesarConversion(double valor) {
        if (!esValorValido(valor)) {  // Paso 1: Validar
            throw new IllegalArgumentException("Valor inválido");
        }
        
        double resultado = convertir(valor);  // Paso 2: Convertir (específico)
        
        return formatearResultado(resultado);  // Paso 3: Formatear
    }
    
    // Método abstracto - cada subclase lo implementa
    protected abstract double convertir(double valor);
    
    // Métodos concretos - comportamiento común
    protected boolean esValorValido(double valor) { /* ... */ }
    protected String formatearResultado(double resultado) { /* ... */ }
}
```

### 2. Strategy Pattern

**Ubicación**: Diferentes implementaciones de `convertir()`

**Implementación**:
```java
// Estrategia para temperatura
public class ConversorTemperatura extends Conversor {
    @Override
    public double convertir(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;  // Estrategia específica
    }
}

// Estrategia para longitud
public class ConversorLongitud extends Conversor {
    @Override
    public double convertir(double metros) {
        return metros * 3.28084;  // Estrategia diferente
    }
}
```

### 3. Factory Pattern (Implícito)

**Ubicación**: Constructor de `CalculadoraConversores`

**Implementación**:
```java
public class CalculadoraConversores {
    private void inicializarConversores() {
        // Factory method implícito
        conversores.add(new ConversorTemperatura());
        conversores.add(new ConversorLongitud());
        conversores.add(new ConversorPeso());
        conversores.add(new ConversorMoneda());
    }
}
```

## 🎨 Principios SOLID Aplicados

### S - Single Responsibility Principle
- ✅ Cada conversor tiene una sola responsabilidad
- ✅ `CalculadoraConversores` solo gestiona conversores
- ✅ `InicioView` solo maneja la interfaz

### O - Open/Closed Principle
- ✅ Abierto para extensión: fácil agregar nuevos conversores
- ✅ Cerrado para modificación: no necesitamos cambiar código existente

### L - Liskov Substitution Principle
- ✅ Cualquier `Conversor` puede sustituir a otro sin romper el código
- ✅ `CalculadoraConversores` funciona con cualquier implementación

### I - Interface Segregation Principle
- ✅ La clase `Conversor` tiene una interfaz mínima y cohesiva
- ✅ No forzamos métodos innecesarios

### D - Dependency Inversion Principle
- ✅ `CalculadoraConversores` depende de la abstracción `Conversor`
- ✅ No depende de implementaciones concretas

## 🚀 Extensibilidad del Sistema

### Agregar un Nuevo Conversor

**Pasos necesarios**:

1. **Crear nueva clase**:
```java
public class ConversorArea extends Conversor {
    public ConversorArea() {
        super("Área", "m²", "ft²");
    }
    
    @Override
    public double convertir(double metrosCuadrados) {
        return metrosCuadrados * 10.7639;
    }
}
```

2. **Registrar en la calculadora**:
```java
private void inicializarConversores() {
    // ... conversores existentes ...
    conversores.add(new ConversorArea());  // ¡Solo esta línea!
}
```

**¡Eso es todo!** No necesitamos:
- ❌ Modificar la interfaz de usuario
- ❌ Cambiar la lógica de conversión
- ❌ Actualizar otros conversores

### Modificar un Conversor Existente

**Ejemplo**: Cambiar la tasa de cambio de moneda

```java
public class ConversorMoneda extends Conversor {
    // Solo cambiar esta constante
    private static final double USD_A_EUR = 0.92;  // Nueva tasa
    
    // El resto del código permanece igual
}
```

## 🔍 Análisis de Complejidad

### Complejidad Temporal
- **Conversión**: O(1) - operación matemática simple
- **Búsqueda de conversor**: O(1) - acceso directo por índice
- **Inicialización**: O(n) - donde n es el número de conversores

### Complejidad Espacial
- **Memoria**: O(n) - almacena n conversores
- **Cada conversor**: O(1) - solo constantes y métodos

### Escalabilidad
- ✅ **Horizontal**: Fácil agregar nuevos tipos de conversión
- ✅ **Vertical**: Fácil mejorar conversores existentes
- ✅ **Mantenimiento**: Cambios aislados en cada clase

## 🛡️ Manejo de Errores

### Estrategia de Validación

```java
// Validación en capas
public double convertir(double valor) {
    // Capa 1: Validación básica (heredada)
    if (!esValorValido(valor)) {
        throw new IllegalArgumentException("Valor inválido");
    }
    
    // Capa 2: Validación específica del dominio
    if (valor < 0) {
        throw new IllegalArgumentException("El valor no puede ser negativo");
    }
    
    // Capa 3: Validación de rango específico
    if (valor > MAX_VALUE) {
        throw new IllegalArgumentException("Valor fuera de rango");
    }
    
    return realizarConversion(valor);
}
```

### Propagación de Errores

```
InicioView → CalculadoraConversores → Conversor específico
    ↑              ↑                        ↑
    │              │                        │
 Muestra error   Propaga error         Lanza excepción
```

## 📊 Métricas de Calidad

### Cohesión
- ✅ **Alta**: Cada clase tiene una responsabilidad clara
- ✅ **Métodos relacionados**: Todos los métodos de una clase trabajan juntos

### Acoplamiento
- ✅ **Bajo**: Las clases dependen de abstracciones, no de implementaciones
- ✅ **Interfaces limpias**: Comunicación mínima entre clases

### Mantenibilidad
- ✅ **Código legible**: Nombres descriptivos y estructura clara
- ✅ **Fácil de modificar**: Cambios localizados
- ✅ **Bien documentado**: Comentarios y documentación completa

---

## 🚀 Próximos Pasos

Continúa explorando:

- [Implementación Paso a Paso](./implementacion-paso-a-paso.md): Cómo crear cada componente
- [Interfaz de Usuario con Vaadin](./interfaz-vaadin.md): Detalles de la UI

---

*Una buena arquitectura es la base de un software exitoso. ¡Nuestro diseño está preparado para crecer y evolucionar!*