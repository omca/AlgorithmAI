package com.test.ai;

public class AprendizaSupervisado1Weather {


  public static void main(String[] args) {
    AprendizaSupervisado1Weather modelo = new AprendizaSupervisado1Weather();

    double[] temperaturas = {10, 15, 25, 30};
    String[] etiquetas = {"FRIO", "FRIO", "CALOR", "CALOR"};

    modelo.entrenar(temperaturas, etiquetas);

    // Probar con nuevas temperaturas
    System.out.println("=== PREDICCIONES ===");
    System.out.println("Ahora probemos con temperaturas nuevas:\n");

    double[] nuevasTemps = {8, 18, 22, 35};

    for (double temp : nuevasTemps) {
      String prediccion = modelo.predecir(temp);
      System.out.println(temp + "°C → " + prediccion);
    }

    System.out.println("\n¡El modelo aprendió sin que le programáramos la regla!");

  }


  // Este es nuestro "modelo" - solo guarda el umbral aprendido
  private double umbral;


  // PASO 1: ENTRENAR con ejemplos
  public void entrenar(double[] temperaturas, String[] etiquetas) {
    System.out.println("=== ENTRENANDO ===");
    System.out.println("Ejemplos que le mostramos:\n");

    // Mostrar los datos
    for (int i = 0; i < temperaturas.length; i++) {
      System.out.println(temperaturas[i] + "°C → " + etiquetas[i]);
    }

    // Encontrar el umbral (punto medio entre frío y calor)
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

    // El umbral es el punto medio
    this.umbral = (maxFrio + minCalor) / 2;

    System.out.println("\n✓ Aprendió que el umbral es: " + umbral + "°C");
    System.out.println("  (Si temp < " + umbral + " → FRIO, sino → CALOR)\n");
  }


  // PASO 2: PREDECIR con nuevos datos
  public String predecir(double temperatura) {
    if (temperatura < umbral) {
      return "FRIO";
    } else {
      return "CALOR";
    }
  }
}



