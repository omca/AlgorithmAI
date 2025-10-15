package com.test.ai.linearreegresion;

import java.util.ArrayList;
import java.util.List;

public class Test1 {

  /**
   * Modelo de regresión lineal: f(x) = wx + b
   *
   * Sistema de predicción de precios de vivienda usando Regresión Lineal Múltiple
   * Variables de entrada: área (m²), número de habitaciones, distancia al centro (km)
   * Variables
   * de salida: precio de alquiler y precio de venta
   */

  public static double predict(double x, double w, double b) {
    return w * x + b;
  }

  // Función de costo (MSE - Error Cuadrático Medio)

  /**
   * Cost Function MSE (Error cuadrático medio) = (1/2m) * sum( (f(x_i) - y_i)^2 )
   * for i = 1 to m = total samples = total X vectors = N
   *
   *
   * @param x: Feature vector
   * @param y: Target vector
   * @param w: Weight
   * @param b: Bias
   * @return the cost
   **/
  public static double computeCost(double[] x, double[] y, double w, double b) {
    int m = x.length;
    double costSum = 0.0;

    for (int i = 0; i < m; i++) {
      double prediction = predict(x[i], w, b);
      double error = prediction - y[i];
      costSum += error * error;
    }

    return costSum / (2.0 * m);
  }

  // Clase para almacenar resultados del entrenamiento
  public record TrainingResult(double w, double b, List<Double> costHistory) {
    public void printModel() {
      System.out.printf("Modelo: f(x) = %.2fx + %.2f%n", w, b);
    }
  }


  // Gradiente descendente
  public static TrainingResult gradientDescent(
    double[] x,
    double[] y,
    double wInit,
    double bInit,
    double alpha,
    int numIterations) {

    double w = wInit;
    double b = bInit;
    int m = x.length;
    List<Double> costHistory = new ArrayList<>();

    System.out.println("Entrenando el modelo...\n");

    for (int iter = 0; iter < numIterations; iter++) {
      // Calcular gradientes
      double djDw = 0.0;
      double djDb = 0.0;

      for (int i = 0; i < m; i++) {
        double prediction = predict(x[i], w, b);
        double error = prediction - y[i];
        djDw += error * x[i];
        djDb += error;
      }

      djDw = djDw / m;
      djDb = djDb / m;

      // Actualizar parámetros
      w = w - alpha * djDw;
      b = b - alpha * djDb;

      // Guardar costo cada 100 iteraciones
      if (iter % 100 == 0) {
        double cost = computeCost(x, y, w, b);
        costHistory.add(cost);
        System.out.printf("Iteración %d: Costo %.4f, w=%.4f, b=%.4f%n",
          iter, cost, w, b);
      }
    }

    return new TrainingResult(w, b, costHistory);
  }

}
