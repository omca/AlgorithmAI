package com.test.ai;

/**
 * DEPRECATED: This class has been refactored into a more maintainable structure.
 *
 * Please use the new implementation:
 * - Model: com.test.ai.classification.model.ThresholdClassifier
 * - Demo: com.test.ai.classification.demo.WeatherClassificationDemo
 *
 * To run the refactored version:
 * mvn exec:java -Dexec.mainClass="com.test.ai.classification.demo.WeatherClassificationDemo"
 *
 * This legacy class is maintained for backward compatibility but delegates
 * to the new implementation.
 */
@Deprecated
public class AprendizaSupervisado1Weather {

  public static void main(String[] args) {
    // Redirect to new implementation
    System.out.println("INFO: This class has been refactored.");
    System.out.println("Redirecting to new implementation...\n");
    com.test.ai.classification.demo.WeatherClassificationDemo.main(args);
  }

  // Legacy implementation preserved below for reference
  // -------------------------------------------------

  private double umbral;

  public void entrenar(double[] temperaturas, String[] etiquetas) {
    System.out.println("=== ENTRENANDO ===");
    System.out.println("Ejemplos que le mostramos:\n");

    for (int i = 0; i < temperaturas.length; i++) {
      System.out.println(temperaturas[i] + "°C → " + etiquetas[i]);
    }

    double maxFrio = 0;
    double minCalor = 100;

    for (int i = 0; i < temperaturas.length; i++) {
      if (etiquetas[i].equals("FRIO")) {
        if (temperaturas[i] > maxFrio) {
          maxFrio = temperaturas[i];
        }
      } else if (etiquetas[i].equals("CALOR")) {
        if (temperaturas[i] < minCalor) {
          minCalor = temperaturas[i];
        }
      }
    }

    this.umbral = (maxFrio + minCalor) / 2;

    System.out.println("\n✓ Aprendió que el umbral es: " + umbral + "°C");
    System.out.println("  (Si temp < " + umbral + " → FRIO, sino → CALOR)\n");
  }

  public String predecir(double temperatura) {
    if (temperatura < umbral) {
      return "FRIO";
    } else {
      return "CALOR";
    }
  }
}



