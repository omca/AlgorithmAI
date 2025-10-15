# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

AlgorithmAI is a Java-based machine learning educational project implementing various AI algorithms from scratch. The project demonstrates supervised learning techniques including classification and regression models without external ML libraries.

## Build System

This is a Maven-based Java 17 project.

**Common commands:**
- Compile: `mvn compile`
- Clean build: `mvn clean compile`
- Run a specific class: `mvn exec:java -Dexec.mainClass="com.test.ai.ClassName"`
  - Example: `mvn exec:java -Dexec.mainClass="com.test.ai.AprendizaSupervisado1Weather"`
  - Example: `mvn exec:java -Dexec.mainClass="com.test.ai.HousingPricePredictionRegresion"`
  - Example: `mvn exec:java -Dexec.mainClass="com.test.ai.linearreegresion.Test1"`

## Code Architecture

### Package Structure

- `com.test.ai` - Main package containing ML implementations
- `com.test.ai.linearreegresion` - Linear regression specific implementations

### Core ML Implementations

**1. Classification Models**

- `AprendizaSupervisado1Weather.java` - Simple supervised learning classifier for temperature-based weather classification (HOT/COLD). Uses threshold-based learning to find decision boundaries from training data.

**2. Regression Models**

- `HousingPricePredictionRegresion.java` - Multiple linear regression implementation predicting both rental and sale prices for housing. Uses gradient descent optimization with multiple features (area, rooms, distance to center). Implements parallel training of two models (rent and sale) with MSE loss calculation.

- `linearreegresion/Test1.java` - Single-variable linear regression foundation implementing the formula f(x) = wx + b. Contains core gradient descent algorithm with cost function (MSE) computation and training history tracking.

### Key ML Concepts Implemented

**Gradient Descent**: Both regression models use gradient descent for optimization. The learning rate (alpha) is critical - `HousingPricePredictionRegresion.java` uses 0.0001 due to multiple features with different scales.

**Cost Functions**: MSE (Mean Squared Error) is used consistently across implementations:
- `Test1.java:34-45` - Basic MSE for single variable
- `HousingPricePredictionRegresion.java:109-116` - MSE for multiple variables

**Model Training Pattern**: All models follow a common pattern:
1. Initialize weights/parameters
2. Feed training data through `train()` or `entrenar()` method
3. Use gradient descent or threshold finding to learn parameters
4. Make predictions with `predict()` or `predecir()` method

### Design Patterns

- Models are implemented as classes with separate training and prediction phases
- Training data is passed as arrays (features and labels/targets)
- Predictions use learned parameters stored as instance variables
- Training methods often print progress/debug information to demonstrate learning process