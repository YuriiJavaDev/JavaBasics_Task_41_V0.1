# Online Store Order Parity Checker (JavaBasics_Task_41_V0.1)

## 📖 Description
This project simulates a basic order sorting mechanism for an e-commerce platform. It utilizes the **Ternary Operator** to perform a parity check on order numbers, classifying them as either "Even" or "Odd".

The goal is to demonstrate concise conditional assignment for data transformation from numeric to string formats.

## 📋 Requirements Compliance
Task 41:
**Determine order parity using the ternary operator.**

**Requirements:**
- Declare an `int` variable named `orderNumber`.
- Assign any integer value to the variable.
- Use a ternary operator to create a `String` variable `orderStatus`.
- Set `orderStatus` to `"Even"` if divisible by 2, otherwise `"Odd"`.
- Output `orderStatus` to the screen.

## 🚀 Architectural Stack
- **Modulo Operation**: Using `% 2` to determine mathematical parity.
- **Ternary Assignment**: Implementing a single-line conditional to populate a `String` variable.
- **Clean Code Localization**: Professional English-only codebase and documentation.

## 🏗️ Implementation Details
- **Conciseness**: Replaces a multi-line `if-else` block with a single, readable line of code.
- **Dynamic Formatting**: The system handles any integer input correctly, providing instant feedback.
- **Clean Code**: Adheres to naming conventions and structured documentation as per the project baseline.

## 🛠 Features
* **Order Classification**: Quick sorting logic based on ID characteristics.
* **Mathematical Logic**: Application of the remainder operator in a business context.

## 📋 Expected result
```text
Order number 42 is: Even
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_41_App.java # Main Entry Point & Parity Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_41_App: Online Store Order Tracking.
 * Demonstrates the use of the ternary operator to categorize
 * order numbers as "Even" or "Odd" for logistics processing.
 */
public class Task_41_App {
    public static void main(String[] args) {
        // Assign any integer to represent the order identification number
        int orderNumber = 42;

        // Use the ternary operator to determine parity
        // Logic: if orderNumber divided by 2 has no remainder, it's Even.
        String orderStatus = (orderNumber % 2 == 0) ? "Even" : "Odd";

        // Output the resulting status to the console
        System.out.println("Order number " + orderNumber + " is: " + orderStatus);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
