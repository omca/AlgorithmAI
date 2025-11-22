package com.test.ai;

import java.util.Arrays;

/**
 * Sistema de predicción de precios de vivienda usando Regresión Lineal Múltiple
 * Variables de entrada: área (m²), número de habitaciones, distancia al centro (km)
 * Variables de salida: precio de alquiler y precio de venta
 */
public class HousingPricePredictionRegresion {


  // Pesos para precio de alquiler (w0=intercepto, w1=área, w2=habitaciones, w3=distancia)
  private double[] weightsRent;
  // Pesos para precio de venta
  private double[] weightsSale;
  // Tasa de aprendizaje
  private double learningRate = 0.1;

  // Parámetros de normalización (media y desviación estándar por característica)
  private double[] featureMeans;
  private double[] featureStdDevs;

  public HousingPricePredictionRegresion() {
    // Inicializar pesos aleatoriamente
    weightsRent = new double[]{0, 0, 0, 0};
    weightsSale = new double[]{0, 0, 0, 0};
  }

  /**
   * Entrenar el modelo con datos de entrenamiento
   * @param features Matriz de características [área, habitaciones, distancia]
   * @param rentPrices Precios reales de alquiler
   * @param epochs Número de iteraciones
   */
  public void train(double[][] features, double[] rentPrices, double[] salePrices, int epochs) {
    System.out.println("=== INICIANDO ENTRENAMIENTO ===\n");

    // Calcular parámetros de normalización con los datos de entrenamiento
    calculateNormalizationParams(features);
    System.out.println("Medias de características: " + Arrays.toString(featureMeans));
    System.out.println("Desviaciones estándar: " + Arrays.toString(featureStdDevs));
    System.out.println();

    // Normalizar características
    double[][] normalizedFeatures = normalizeFeatures(features);

    for (int epoch = 0; epoch < epochs; epoch++) {
      // Entrenar modelo de alquiler con datos normalizados
      trainModel(normalizedFeatures, rentPrices, weightsRent);

      // Entrenar modelo de venta con datos normalizados
      trainModel(normalizedFeatures, salePrices, weightsSale);

      // Mostrar progreso cada 100 épocas
      if ((epoch + 1) % 100 == 0) {
        double errorRent = calculateMSE(normalizedFeatures, rentPrices, weightsRent);
        double errorSale = calculateMSE(normalizedFeatures, salePrices, weightsSale);
        System.out.printf("Época %d - Error Alquiler: %.2f, Error Venta: %.2f\n", epoch + 1, errorRent, errorSale);
      }
    }

    System.out.println("\n=== ENTRENAMIENTO COMPLETADO ===\n");
    System.out.println("Pesos finales para ALQUILER: " + Arrays.toString(weightsRent));
    System.out.println("Pesos finales para VENTA: " + Arrays.toString(weightsSale));
  }

  /**
   * Entrenar un modelo usando descenso de gradiente
   */
  private void trainModel(double[][] features, double[] actualPrices, double[] weights) {
    int n = features.length;

    for (int i = 0; i < n; i++) {
      // Predicción actual
      double prediction = predict(features[i], weights);

      // Calcular error
      double error = prediction - actualPrices[i];

      // Actualizar pesos usando descenso de gradiente
      weights[0] -= learningRate * error; // bias/intercepto
      weights[1] -= learningRate * error * features[i][0]; // área
      weights[2] -= learningRate * error * features[i][1]; // habitaciones
      weights[3] -= learningRate * error * features[i][2]; // distancia
    }
  }

  /**
   * Realizar predicción con un conjunto de características.
   *
   */
  private double predict(double[] features, double[] weights) {
    return weights[0] +
      weights[1] * features[0] +
      weights[2] * features[1] +
      weights[3] * features[2];
  }

  /**
   * Predecir precio de alquiler
   */
  public double predictRent(double area, double rooms, double distance) {
    // Normalizar las características de entrada usando los parámetros aprendidos
    double[] normalizedInput = normalizeFeature(new double[]{area, rooms, distance});
    return predict(normalizedInput, weightsRent);
  }

  /**
   * Predecir precio de venta
   */
  public double predictSale(double area, double rooms, double distance) {
    // Normalizar las características de entrada usando los parámetros aprendidos
    double[] normalizedInput = normalizeFeature(new double[]{area, rooms, distance});
    return predict(normalizedInput, weightsSale);
  }

  /**
   * Calcular Error Cuadrático Medio (MSE).
   * Error Cuadrático Medio mide qué tan lejos están las predicciones
   * del modelo (ŷ) respecto a los valores reales (y)
   */
  private double calculateMSE(double[][] features, double[] actualPrices, double[] weights) {
    double sum = 0;
    for (int i = 0; i < features.length; i++) {
      double prediction = predict(features[i], weights);
      sum += Math.pow(prediction - actualPrices[i], 2);
    }
    return sum / features.length;
  }

  /**
   * Calcular parámetros de normalización (media y desviación estándar).
   * Esto debe ejecutarse una vez con los datos de entrenamiento.
   */
  private void calculateNormalizationParams(double[][] features) {
    int numFeatures = features[0].length;
    int numSamples = features.length;

    featureMeans = new double[numFeatures];
    featureStdDevs = new double[numFeatures];

    // Calcular medias
    for (int j = 0; j < numFeatures; j++) {
      double sum = 0;
      for (int i = 0; i < numSamples; i++) {
        sum += features[i][j];
      }
      featureMeans[j] = sum / numSamples;
    }

    // Calcular desviaciones estándar
    for (int j = 0; j < numFeatures; j++) {
      double sumSquaredDiff = 0;
      for (int i = 0; i < numSamples; i++) {
        double diff = features[i][j] - featureMeans[j];
        sumSquaredDiff += diff * diff;
      }
      featureStdDevs[j] = Math.sqrt(sumSquaredDiff / numSamples);

      // Evitar división por cero
      if (featureStdDevs[j] == 0) {
        featureStdDevs[j] = 1;
      }
    }
  }

  /**
   * Normalizar un conjunto de características usando Z-score normalization.
   * Formula: (x - media) / desviación_estándar
   */
  private double[][] normalizeFeatures(double[][] features) {
    int numSamples = features.length;
    int numFeatures = features[0].length;
    double[][] normalized = new double[numSamples][numFeatures];

    for (int i = 0; i < numSamples; i++) {
      for (int j = 0; j < numFeatures; j++) {
        normalized[i][j] = (features[i][j] - featureMeans[j]) / featureStdDevs[j];
      }
    }
    return normalized;
  }

  /**
   * Normalizar un único vector de características.
   */
  private double[] normalizeFeature(double[] feature) {
    double[] normalized = new double[feature.length];
    for (int i = 0; i < feature.length; i++) {
      normalized[i] = (feature[i] - featureMeans[i]) / featureStdDevs[i];
    }
    return normalized;
  }

  /**
   * Método principal con datos de ejemplo
   */
  public static void main(String[] args) {

    // **************1111111**************************

    // Datos de entrenamiento
    // Formato: {área (m²), habitaciones, distancia al centro (km)}
    // tamano - nro habitacioines - distancia del centro {50, 1, 10}
    double[][] trainingFeatures = {
      {50, 1, 10},   // Apartamento pequeño, lejos del centro
      {80, 2, 5},    // Apartamento medio, cerca del centro
      {120, 3, 3},   // Casa grande, muy cerca del centro
      {65, 2, 8},    // Apartamento medio, lejos
      {100, 3, 4},   // Casa grande, cerca
      {45, 1, 12},   // Apartamento pequeño, muy lejos
      {90, 2, 6},    // Apartamento grande, distancia media
      {150, 4, 2},   // Casa muy grande, muy cerca
      {70, 2, 7},    // Apartamento medio, distancia media
      {110, 3, 5}    // Casa grande, cerca
    };

    // Precios de alquiler mensuales (en dólares)
    double[] rentPrices = {400, 650, 950, 550, 800, 350, 700, 1200, 600, 850};

    // Precios de venta (en miles de dólares)
    double[] salePrices = {80, 150, 250, 120, 200, 70, 160, 350, 140, 220};

    // Crear y entrenar el modelo
    HousingPricePredictionRegresion model = new HousingPricePredictionRegresion();
    model.train(trainingFeatures, rentPrices, salePrices, 1000);

    // Realizar predicciones
    System.out.println("\n=== PREDICCIONES ===\n");

    // Caso 1: Apartamento de 75m², 2 habitaciones, a 6km del centro
    double area1 = 75, rooms1 = 2, distance1 = 6;
    System.out.printf("Vivienda 1: %.0fm², %.0f habitaciones, %.0fkm del centro\n",
      area1, rooms1, distance1);
    System.out.printf("  → Alquiler predicho: $%.2f/mes\n",
      model.predictRent(area1, rooms1, distance1));
    System.out.printf("  → Venta predicho: $%.2fk\n\n",
      model.predictSale(area1, rooms1, distance1));

    // Caso 2: Casa de 130m², 4 habitaciones, a 3km del centro
    double area2 = 130, rooms2 = 4, distance2 = 3;
    System.out.printf("Vivienda 2: %.0fm², %.0f habitaciones, %.0fkm del centro\n",
      area2, rooms2, distance2);
    System.out.printf("  → Alquiler predicho: $%.2f/mes\n",
      model.predictRent(area2, rooms2, distance2));
    System.out.printf("  → Venta predicho: $%.2fk\n\n",
      model.predictSale(area2, rooms2, distance2));

    // Caso 3: Apartamento pequeño de 55m², 1 habitación, a 15km del centro
    double area3 = 55, rooms3 = 1, distance3 = 15;
    System.out.printf("Vivienda 3: %.0fm², %.0f habitaciones, %.0fkm del centro\n",
      area3, rooms3, distance3);
    System.out.printf("  → Alquiler predicho: $%.2f/mes\n",
      model.predictRent(area3, rooms3, distance3));
    System.out.printf("  → Venta predicho: $%.2fk\n",
      model.predictSale(area3, rooms3, distance3));
  }


}
