# Paquete de Clasificación del Clima

Implementación refactorizada del modelo de clasificación de temperatura con arquitectura mejorada y mejores prácticas.

## Estructura del Paquete

```
com.test.ai.classification/
├── model/
│   └── ThresholdClassifier.java       # Modelo ML principal
├── data/
│   └── TrainingData.java               # Encapsulación de datos de entrenamiento
├── util/
│   └── WeatherCategory.java            # Enum de categorías con seguridad de tipos
└── demo/
    └── WeatherClassificationDemo.java  # Clase de demostración/principal
```

## Ejecutar la Demostración

```bash
# Nueva implementación
mvn exec:java -Dexec.mainClass="com.test.ai.classification.demo.WeatherClassificationDemo"

# Clase heredada (redirige a la nueva implementación)
mvn exec:java -Dexec.mainClass="com.test.ai.AprendizaSupervisado1Weather"
```

## Mejoras Principales

### 1. **Separación de Responsabilidades**
- **Model** (`ThresholdClassifier`): Lógica ML pura, sin I/O
- **Data** (`TrainingData`): Encapsula conjuntos de datos de entrenamiento con validación
- **Util** (`WeatherCategory`): Categorías con seguridad de tipos (enum en lugar de strings)
- **Demo**: Código de demostración orientado al usuario

### 2. **Seguridad de Tipos**
- Usa enum `WeatherCategory` en lugar de literales de string
- Previene errores tipográficos y errores en tiempo de ejecución
- Mejor soporte de autocompletado en el IDE

### 3. **Validación**
- `TrainingData` valida que las longitudes de los arrays coincidan
- `ThresholdClassifier` verifica que ambas categorías estén presentes en los datos de entrenamiento
- Manejo apropiado de excepciones con mensajes descriptivos

### 4. **Encapsulación**
- Copia defensiva de arrays
- Validación de estado (entrenado vs no entrenado)
- Sin acceso directo a campos

### 5. **Documentación**
- Comentarios JavaDoc en todos los métodos públicos
- Documentación clara a nivel de clase
- Anotaciones de complejidad (O(n) entrenamiento, O(1) predicción)

### 6. **Testeabilidad**
- Sin System.out en las clases del modelo
- Fácil de probar con unit tests
- Dependencias simulables (mockable)

## Ejemplo de Uso

```java
// Crear datos de entrenamiento
TrainingData data = TrainingData.fromSpanishLabels(
    new double[]{10, 15, 25, 30},
    new String[]{"FRIO", "CALOR", "CALOR", "CALOR"}
);

// Entrenar clasificador
ThresholdClassifier classifier = new ThresholdClassifier();
classifier.train(data);

// Realizar predicciones
WeatherCategory prediction = classifier.predict(18.0);
System.out.println(prediction); // CALOR
```

## Patrones de Diseño Utilizados

- **Value Object**: `TrainingData` - inmutable, encapsula datos relacionados
- **Factory Method**: `TrainingData.fromSpanishLabels()` - construcción alternativa
- **State Pattern**: `ThresholdClassifier.isTrained()` - rastrea el estado del modelo
- **Defensive Copying**: Los arrays se clonan para prevenir modificación externa

## Compatibilidad con Versiones Anteriores

La clase original `AprendizaSupervisado1Weather` está marcada como `@Deprecated` pero sigue siendo funcional. Redirige a la nueva implementación mientras preserva el código heredado como referencia.