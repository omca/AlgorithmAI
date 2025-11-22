package com.test.ai.classification.model;

import com.test.ai.classification.data.TrainingData;
import com.test.ai.classification.util.WeatherCategory;

import java.util.stream.IntStream;

// 1. entrena el clasificador para encontrar el umbral óptimo.
// 2. encuentra la temperatura maxima para una categoria dada usando streams.
// 3. encuentra la temperatura minima para una categoria dada usando streams.
// 4. predicción de categoría climática para una temperatura dada.
// 5. devuelve el valor del umbral

/**
 * A binary threshold-based classifier for temperature categorization.
 *
 * This classifier learns a single threshold value that separates two classes (COLD/HOT).
 * The learning algorithm finds the optimal threshold as the midpoint between:
 * - The maximum temperature in the COLD class
 * - The minimum temperature in the HOT class
 *
 * Training complexity: O(n) where n is the number of training samples
 * Prediction complexity: O(1)
 */
public class ThresholdClassifier {
    // umbral
    private double threshold;

    // indicador si está entrenado o no
    private boolean isTrained = false;

    /**
     * Trains the classifier to find the optimal threshold.
     *
     * @param data Training data containing temperatures and their categories
     * @throws IllegalArgumentException if data contains only one category
     */
    public void train(TrainingData data) {
        double[] temperatures = data.getTemperatures();
        String[] categories = data.getCategories();

        // Find boundary temperatures using declarative streams
        double maxCold = findMaxTemperatureFor(WeatherCategory.COLD.toString(), temperatures, categories);
        double minHot = findMinTemperatureFor(WeatherCategory.HOT.toString(), temperatures, categories);

        // Calculate threshold as the midpoint
        this.threshold = (maxCold + minHot) / 2.0;
        this.isTrained = true;
    }

    /**
     * Finds the maximum temperature for a given category using streams.
     * Declarative approach: filters by category, then finds max.
     *
     * @param targetCategory The category to search for
     * @param temperatures Array of temperature values
     * @param categories Array of corresponding categories
     * @return Maximum temperature for the target category
     * @throws IllegalArgumentException if no samples of the category are found
     */
    private double findMaxTemperatureFor(String targetCategory,
                                         double[] temperatures,
                                         String[] categories) {
        return IntStream.range(0, temperatures.length)
                .filter(i -> {
                    return categories[i] == targetCategory;
                })
                .mapToDouble(i -> {
                    return temperatures[i];
                })
                .max()
                .orElseThrow(() -> new IllegalArgumentException(
                    "Training data must contain examples of " + targetCategory + " category"
                ));
    }

    /**
     * Finds the minimum temperature for a given category using streams.
     * Declarative approach: filters by category, then finds min.
     *
     * @param targetCategory The category to search for
     * @param temperatures Array of temperature values
     * @param categories Array of corresponding categories
     * @return Minimum temperature for the target category
     * @throws IllegalArgumentException if no samples of the category are found
     */
    private double findMinTemperatureFor(String targetCategory,
                                         double[] temperatures,
                                         String[] categories) {
        return IntStream.range(0, temperatures.length)
                .filter(i -> categories[i] == targetCategory)
                .mapToDouble(i -> temperatures[i])
                .min()
                .orElseThrow(() -> new IllegalArgumentException(
                    "Training data must contain examples of " + targetCategory + " category"
                ));
    }

    /**
     * Predicts the weather category for a given temperature.
     *
     * @param temperature Temperature value to classify
     * @return Predicted weather category (COLD or HOT)
     * @throws IllegalStateException if the model hasn't been trained yet
     */
    public WeatherCategory predict(double temperature) {
        if (!isTrained) {
            throw new IllegalStateException("Model must be trained before making predictions");
        }

        return temperature < threshold ? WeatherCategory.COLD : WeatherCategory.HOT;
    }

    /**
     * Returns the learned threshold value.
     *
     * @return The threshold temperature
     * @throws IllegalStateException if the model hasn't been trained yet
     */
    public double getThreshold() {
        if (!isTrained) {
            throw new IllegalStateException("Model must be trained first");
        }
        return threshold;
    }

}
