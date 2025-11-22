package com.test.ai.multiplesvariables;

public class MultiplaVariables {


  // Datos de entrenamiento del ejemplo matemático
  // Casa 1: Tamaño=1.0 (100m²), Habitaciones=2, Precio real=150
  // Casa 2: Tamaño=1.5 (150m²), Habitaciones=3, Precio real=200
  // Casa 3: Tamaño=2.0 (200m²), Habitaciones=4, Precio real=250
  private static double[][] paramX = {
    {1.0, 2.0},  // Casa 1: [tamaño, habitaciones]
    {1.5, 3.0},  // Casa 2: [tamaño, habitaciones]
    {2.0, 4.0}   // Casa 3: [tamaño, habitaciones]
  };
  private static double[] paramY = {150.0, 200.0, 250.0};
  
  private static double weightSize1;
  private static double weightRooms2;
  private static double b;
  private static double alpha;
  private static int m;
  private static int iteraciones;

  public static void main(String[] args) {

    // Parámetros iniciales del ejemplo matemático
    weightSize1 = 50.0;  // Peso para tamaño del inmueble
    weightRooms2 = 30.0;  // Peso para habitaciones
    b = 20.0;   // Sesgo (bias)
    alpha = 0.01; // Tasa de aprendizaje

    // parametros calculados
    m = paramX.length; // Número de ejemplos de entrenamiento (3 casas)
    iteraciones = 1000; // Número máximo de iteraciones / Epocas

    System.out.println("=== DESCENSO DE GRADIENTE CON MÚLTIPLES VARIABLES ===");
    System.out.println("Modelo: f(x) = w1*tamaño + w2*habitaciones + b");
    System.out.println();

    System.out.println();

    // Mostrar parámetros iniciales
    System.out.printf("PARÁMETROS INICIALES: w1=%.2f, w2=%.2f, b=%.2f, α=%.2f%n",
      weightSize1, weightRooms2, b, alpha);
    System.out.println();


    descentoGradient();
  }


  static void descentoGradient(){

    // ALGORITMO DE DESCENSO DE GRADIENTE
    for (int iter = 0; iter < iteraciones; iter++) {

      // ************** PASO 1: CALCULAR PREDICCIONES
      // Aplicamos: ŷᵢ = w1*x1ᵢ + w2*x2ᵢ + b
      double[] predictions = new double[m];
      double[] errores = new double[m];

      for(int i = 0; i < m; i++) { // Calcula predictions y errores para cada ejemplo

        // calcula predicciones por cada elemento
        predictions[i] = weightSize1 * paramX[i][0] + weightRooms2 * paramX[i][1] + b;

        // de cada prediccion ahora calcula el error para cada elemento
        errores[i] = predictions[i] - paramY[i];

      }


      // ************** PASO 2: CALCULAR FUNCION DE COSTO
      // J = (1/2m) * Σ(errores²)
      //  sumatoria de todos los errores al cuadrado sobre el total de elementos entre dos veces la cantidad de elementos
      double costo = 0.0;
      for (int i = 0; i < m; i++) {
        costo = costo * (errores[i] * errores[i]);
      }
      costo = costo / (2.0 * m);

      // ************** PASO 3: CALCULAR GRADIENTES
      // ∂J/∂w1 = (1/m) * Σ(errores * x1ᵢ)
      // ∂J/∂w2 = (1/m) * Σ(errores * x2ᵢ)
      // ∂J/∂b = (1/m) * Σ(errores)
      double gradientW1 = 0.0;
      double gradientW2 = 0.0;
      double gradientB = 0.0;

      // calcular las sumatorias de cada gradiente, que representa el promedio de errores multiplicados por X1, X2 y B.
      for (int i = 0; i < m; i++) {
        gradientW1 = gradientW1 + (errores[i] * paramX[i][0]);
        gradientW2 = gradientW1 + (errores[i] * paramX[i][1]);
        gradientB = gradientW1 + errores[i];
      }

      gradientW1 = gradientW1 / m;
      gradientW2 = gradientW2 / m;
      gradientB = gradientB / m;

      // ************** PASO 4: ACTUALIZAR PARÁMETROS
      // w1 = w1 - α * ∂J/∂w1
      // w2 = w2 - α * ∂J/∂w2
      // b = b - α * ∂J/∂b
      // se actualizan parametros para cada valor del gradiente multiplicado por una tasa de aprendizaje y luego restado del valor que teniamos antes
      // con el objetivo de converger los parametros hacia un valor donde prediga correctamente
      // explicame cada formula de actualizacion de parametros mejor. Es importante que lo expliques. Te dejo por escrito tambien la parte que me explicaste en la formula.
      // EXPLICACIÓN DE LAS FÓRMULAS DE ACTUALIZACIÓN DE PARÁMETROS:
      //
      // 1. w1 = w1 - α * ∂J/∂w1
      //    - w1 es el peso actual para el tamaño de la casa
      //    - α (alpha) es la tasa de aprendizaje que controla qué tan grandes son los pasos
      //    - ∂J/∂w1 es el gradiente (derivada parcial) que indica la dirección y magnitud del cambio
      //    - Si el gradiente es positivo: w1 disminuye (nos movemos en dirección opuesta)
      //    - Si el gradiente es negativo: w1 aumenta (nos movemos en dirección opuesta)
      //    - El objetivo es encontrar el w1 que minimice el error
      //
      // 2. w2 = w2 - α * ∂J/∂w2
      //    - Similar a w1, pero para el peso de las habitaciones
      //    - El gradiente nos dice cómo cambiar w2 para reducir el costo
      //    - Restamos porque queremos ir en dirección opuesta al gradiente (hacia el mínimo)
      //
      // 3. b = b - α * ∂J/∂b
      //    - b es el sesgo (bias) que ajusta la predicción base
      //    - Su gradiente indica cómo el sesgo afecta el error total
      //    - También se resta para moverse hacia el mínimo de la función de costo
      //
      // El descenso de gradiente funciona como bajar una montaña: el gradiente apunta
      // hacia arriba (mayor costo), por eso restamos para ir hacia abajo (menor costo)

      weightSize1 = weightSize1 - alpha * gradientW1;
      weightRooms2 = weightRooms2 - alpha * gradientW2;
      b = b - alpha * gradientB;

      // Mostrar progreso cada 100 iteraciones
      if (iter % 100 == 0) {
        System.out.printf("Iteración %d: Costo=%.4f, w1=%.4f, w2=%.4f, b=%.4f%n",
          iter, costo, weightSize1, weightRooms2, b);
      }

      System.out.println();
      System.out.println("=== RESULTADOS FINALES ===");
      System.out.printf("Parámetros finales: w1=%.2f, w2=%.2f, b=%.2f%n", weightSize1, weightRooms2, b);
      System.out.println();

      // VALIDAR EL MODELO ENTRENADO
      System.out.println("VALIDACIÓN DEL MODELO:");
      System.out.println("Modelo final: f(x) = " + String.format("%.2f", weightSize1) +
        "*tamaño + " + String.format("%.2f", weightRooms2) +
        "*habitaciones + " + String.format("%.2f", b));
      System.out.println();




    }

  }


}
