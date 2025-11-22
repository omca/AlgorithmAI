package com.test.ai.classification.demo;

import com.test.ai.classification.data.TrainingData;
import com.test.ai.classification.model.ThresholdClassifier;
import com.test.ai.classification.util.WeatherCategory;

/**
 * Demonstration of the ThresholdClassifier for weather temperature classification.
 *
 * This demo shows how a simple supervised learning algorithm can learn to classify
 * temperatures into COLD/HOT categories by finding an optimal threshold from training data.
 */
public class WeatherClassificationDemo {

    public static void main(String[] args) {
        // Create training data
        double[] temperatures = {10, 15, 25, 30};
        String[] weathers = {"COLD", "COLD", "HOT", "HOT"};

        TrainingData trainingData = new TrainingData(temperatures, weathers);

        // Create and train the classifier
        ThresholdClassifier classifier = new ThresholdClassifier();

        System.out.println("=== ENTRENANDO ===");
        System.out.println("Ejemplos que le mostramos:\n");
        System.out.println(trainingData);

        classifier.train(trainingData);

        System.out.println("✓ Aprendió que el umbral es: " + classifier.getThreshold() + "°C");
        System.out.println("  (Si temp < " + classifier.getThreshold() + " → FRIO, sino → CALOR)\n");

        // Make predictions on new data
        System.out.println("=== PREDICCIONES ===");
        System.out.println("Ahora probemos con temperaturas nuevas:\n");

        double[] newTemperatures = {8, 18, 22, 35};

        for (double temp : newTemperatures) {
            WeatherCategory prediction = classifier.predict(temp);
            System.out.println(temp + "°C → " + prediction);
        }

        System.out.println("\n¡El modelo aprendió sin que le programáramos la regla!");
    }
}
