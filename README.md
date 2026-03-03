# Travel Companion Converter  
Android Application – SIT305 Task 2.1P  

---

##Overview

Travel Companion Converter is an Android application developed as part of SIT305.  
The app provides multiple unit conversion tools designed for travelers and general users.

It supports three main conversion categories:

-  Currency Conversion
-  Temperature Conversion
-  Fuel & Distance Conversion

The application is designed with input validation, user-friendly interaction, and structured logic implementation.


## Features

###  Currency Conversion
- USD
- AUD
- EUR
- JPY
- GBP
- Fixed exchange rates (via USD intermediary conversion)

###  Temperature Conversion
- Celsius
- Fahrenheit
- Kelvin
- Supports negative values
- Implements standard mathematical formulas

###  Fuel & Distance Conversion
- mpg ↔ km/L
- Gallon (US) ↔ Liter
- Nautical Mile ↔ Kilometer
- Prevents unsupported unit pair conversions

---

## Input Validation

The app includes:

- Empty input checking
- Invalid number detection
- Decimal support
- Category-based negative value restrictions
- Same-unit conversion handling
- Friendly error messaging

---

## Research Component: On-Device AI (Gemini Nano)

As part of Subtask 3, research was conducted on Google’s Gemini Nano model.

Key research findings:

- On-device AI improves privacy by reducing cloud data transmission.
- It enables offline functionality.
- It supports local text processing and summarisation.
- It can detect sensitive information before upload.
- It allows personalization without server-side tracking.

The research highlights how on-device AI can enhance Android applications beyond simple conversion tools.

---

## Technical Implementation

- Language: Java
- IDE: Android Studio
- Architecture: Single-Activity structured implementation
- UI Components:
  - Spinner
  - EditText
  - Button
  - TextView
- Conversion logic separated into:
  - `convertCurrency()`
  - `convertTemperature()`
  - `convertFuelDistance()`

The design prioritizes readability, modularity, and maintainability.


## How to Run

1. Clone the repository
2. Open in Android Studio
3. Build the project
4. Run on emulator or physical Android device

Minimum recommended SDK: API 26+

##Project Structure

