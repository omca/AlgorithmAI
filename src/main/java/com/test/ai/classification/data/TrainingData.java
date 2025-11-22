package com.test.ai.classification.data;

import com.test.ai.classification.util.WeatherCategory;

/**
 * Encapsulates training data for temperature classification.
 * Provides validation and type-safe access to features and labels.
 */
public class TrainingData {
    private final double[] temperatures;
    private final String[] categories;

    /**
     * Creates a new TrainingData instance.
     *
     * @param temperatures Array of temperature values (features)
     * @param categories Array of corresponding weather categories (labels)
     * @throws IllegalArgumentException if arrays are null, empty, or have different lengths
     */
    public TrainingData(double[] temperatures, String[] categories) {
        validateInputs(temperatures, categories);
        this.temperatures = temperatures.clone(); // Defensive copy
        this.categories = categories.clone();
    }

    private void validateInputs(double[] temperatures, String[] categories) {
        if (temperatures == null || categories == null) {
            throw new IllegalArgumentException("Temperatures and categories cannot be null");
        }
        if (temperatures.length == 0 || categories.length == 0) {
            throw new IllegalArgumentException("Training data cannot be empty");
        }
        if (temperatures.length != categories.length) {
            throw new IllegalArgumentException(
                String.format("Array lengths must match: temperatures=%d, categories=%d",
                    temperatures.length, categories.length)
            );
        }
    }

    public double[] getTemperatures() {
        return temperatures.clone(); // Return defensive copy
    }

    public String[] getCategories() {
        return categories.clone();
    }

    public int size() {
        return temperatures.length;
    }

    /**
     * Returns a formatted string representation of the training data.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Training Data:\n");
        for (int i = 0; i < temperatures.length; i++) {
            sb.append(String.format("  %.1f°C → %s\n", temperatures[i], categories[i]));
        }
        return sb.toString();
    }
}
