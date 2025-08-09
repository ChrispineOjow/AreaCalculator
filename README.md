# Area Calculator Java Program

## Overview

This Java console application calculates the area of different geometric shapes based on user input. It currently supports:

- Circle (using radius or diameter)
- Rectangle (using length and width)
- Triangle (using base and height, or the lengths of all three sides)

The program prompts the user to select the shape and then enter the relevant measurements, performing the area calculation using standard formulas.

---

## Features

- Interactive user input handling with validation of shape and measurement types.
- Area calculation for:
    - Circles (radius or diameter input)
    - Rectangles (length and width)
    - Triangles (base & height or Heron's formula using three sides)
- Friendly prompts and error messages for incorrect inputs.
- Prints the computed area in square centimeters (cm²).

---

## How to Run

1. Compile the Java source code:


2. Run the program:


3. Follow the on-screen prompts to input the shape and its measurements.

---

## Usage Example


---

## Code Structure

- **`Main` class**: Contains the main method to handle user interaction and calls area calculation methods.
- **Area calculation methods**:
    - `calculateAreaOfCircle(float radius)`
    - `calculateAreOfRectangle(float length, float width)`
    - `calculateAreaOfTriangleWithHeight(float base, float height)`
    - `calculateAreaOfTriangleWithoutHeight(float a, float b, float c)` (using Heron's formula)

---

## Assumptions

- All length measurements are entered in centimeters.
- Output area values are in square centimeters.
- User input for answers like "radius", "diameter", "yes", "no" is case-insensitive.
- Triangle side lengths are assumed to form a valid triangle (no explicit check currently).

---

## Possible Improvements

- Add validation to ensure numeric inputs are positive and make sense physically.
- Support additional shapes such as squares, trapezoids, or ellipses.
- Loop the program to allow multiple calculations without restarting.
- Validate triangle side lengths to enforce the triangle inequality.
- Add unit flexibility (e.g., meters, inches) with unit conversion.

---

## Contact

For any questions, suggestions, or contributions, feel free to contact me.

---

Thank you for using the Area Calculator Java Program!

