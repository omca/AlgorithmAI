f(x) = w₁·x₁ + w₂·x₂ + b
```

**Datos de entrenamiento:**
```
Casa 1: Tamaño=1.0 (100m²), Habitaciones=2, Precio real=150
Casa 2: Tamaño=1.5 (150m²), Habitaciones=3, Precio real=200  
Casa 3: Tamaño=2.0 (200m²), Habitaciones=4, Precio real=250
```

## Iteración 1: Valores iniciales

**Parámetros iniciales:**
```
w₁ = 50 (peso para tamaño)
w₂ = 30 (peso para habitaciones)
b = 20 (sesgo)
α = 0.01 (tasa de aprendizaje)
```

### Paso 1: Calcular predicciones

**Casa 1:**
```
ŷ₁ = 50×1.0 + 30×2 + 20 = 50 + 60 + 20 = 130
Error₁ = 130 - 150 = -20
```

**Casa 2:**
```
ŷ₂ = 50×1.5 + 30×3 + 20 = 75 + 90 + 20 = 185
Error₂ = 185 - 200 = -15
```

**Casa 3:**
```
ŷ₃ = 50×2.0 + 30×4 + 20 = 100 + 120 + 20 = 240
Error₃ = 240 - 250 = -10
```

### Paso 2: Calcular función de costo
```
J = (1/2m)×Σ(errores²) = (1/6)×((-20)² + (-15)² + (-10)²)
J = (1/6)×(400 + 225 + 100) = (1/6)×725 = 120.83
```

### Paso 3: Calcular gradientes

**Para w₁:**
```
∂J/∂w₁ = (1/m)×Σ(error × x₁)
= (1/3)×((-20×1.0) + (-15×1.5) + (-10×2.0))
= (1/3)×(-20 - 22.5 - 20)
= (1/3)×(-62.5) = -20.83
```

**Para w₂:**
```
∂J/∂w₂ = (1/m)×Σ(error × x₂)
= (1/3)×((-20×2) + (-15×3) + (-10×4))
= (1/3)×(-40 - 45 - 40)
= (1/3)×(-125) = -41.67
```

**Para b:**
```
∂J/∂b = (1/m)×Σ(error)
= (1/3)×(-20 + (-15) + (-10))
= (1/3)×(-45) = -15
```

### Paso 4: Actualizar parámetros
```
w₁ = w₁ - α×(∂J/∂w₁) = 50 - 0.01×(-20.83) = 50 + 0.21 = 50.21
w₂ = w₂ - α×(∂J/∂w₂) = 30 - 0.01×(-41.67) = 30 + 0.42 = 30.42
b = b - α×(∂J/∂b) = 20 - 0.01×(-15) = 20 + 0.15 = 20.15
```

## Iteración 2: Con nuevos parámetros

**Nuevos parámetros:**
```
w₁ = 50.21
w₂ = 30.42
b = 20.15
```

### Nuevas predicciones:

**Casa 1:**
```
ŷ₁ = 50.21×1.0 + 30.42×2 + 20.15 = 50.21 + 60.84 + 20.15 = 131.20
Error₁ = 131.20 - 150 = -18.80
```

**Casa 2:**
```
ŷ₂ = 50.21×1.5 + 30.42×3 + 20.15 = 75.32 + 91.26 + 20.15 = 186.73
Error₂ = 186.73 - 200 = -13.27
```

**Casa 3:**
```
ŷ₃ = 50.21×2.0 + 30.42×4 + 20.15 = 100.42 + 121.68 + 20.15 = 242.25
Error₃ = 242.25 - 250 = -7.75
```

### Nueva función de costo:
```
J = (1/6)×((-18.80)² + (-13.27)² + (-7.75)²)
J = (1/6)×(353.44 + 176.09 + 60.06) = (1/6)×589.59 = 98.27
```

**¡El costo bajó de 120.83 a 98.27!**

## Resumen del proceso:

1. **Empezamos** con parámetros aleatorios
2. **Calculamos predicciones** para todos los datos
3. **Medimos el error** comparando con valores reales
4. **Calculamos gradientes** (qué tanto cambiar cada parámetro)
5. **Actualizamos parámetros** moviéndonos en dirección opuesta al gradiente
6. **Repetimos** hasta que el error sea mínimo

**Después de muchas iteraciones, los parámetros convergen a:**
```
w₁ ≈ 80 (el tamaño influye mucho en el precio)
w₂ ≈ 25 (las habitaciones también importan)
b ≈ 50 (precio base)