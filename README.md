# Kotlin Employee Salary Calculator

This project demonstrates core Object-Oriented Programming (OOP) principles in Kotlin by modeling different types of employees and calculating their salaries. It showcases inheritance, polymorphism, and encapsulation, along with modern Kotlin features for data manipulation.

## Concepts Demonstrated

This program is a practical exercise in the following key concepts:

### Object-Oriented Programming (OOP)
- **Inheritance**: A base `Employee` class is extended by `FullTimeEmployee` and `PartTimeEmployee` subclasses to share common code.
- **Polymorphism**: The `calculateSalary()` function is overridden in each subclass, allowing the program to call the correct implementation at runtime, even when treating all employees as `Employee` objects.
- **Encapsulation**: The `baseSalary` property is `protected`, hiding it from outside code while allowing access within the class hierarchy. The `name` property is public for easy access.
- **Abstraction**: The `Employee` class provides a simple, abstract interface (`calculateSalary()`) that hides the complex implementation details of each employee type.

### Kotlin Language Features
- **`open` and `override` Keywords**: Used to enable inheritance and provide custom implementations in subclasses.
- **Primary Constructor**: A concise way to declare class properties and initialize them simultaneously.
- **Higher-Order Functions**: The `associateBy` function is used to transform a list of employees into a `Map` for efficient lookup.
- **Collection Destructuring**: The `for ((employee, salary) in map)` loop elegantly unpacks map entries into separate variables.
- **String Formatting**: Uses string templates and the `format` function to produce clean, readable output.

## Project Structure

The program is composed of three main classes:

1.  **`Employee` (Base Class)**: Defines common properties like `name` and `baseSalary`, and provides a default `calculateSalary()` method.
2.  **`FullTimeEmployee` (Subclass)**: Inherits from `Employee` and adds a `bonus` to the calculated salary.
3.  **`PartTimeEmployee` (Subclass)**: Inherits from `Employee` but overrides the salary calculation to be based on an `hourlyRate` and `hoursWorked`.

## How to Run

You can run this code in any environment that supports Kotlin.

### Option 1: Using IntelliJ IDEA or Android Studio
1.  Create a new Kotlin project.
2.  Copy and paste the code into the `main.kt` file.
3.  Click the green "Play" button next to the `main` function.

### Option 2: Using the Command Line
1.  Save the code in a file named `main.kt`.
2.  Compile the code:
    ```sh
    kotlinc main.kt -include-runtime -d main.jar
    ```
3.  Run the compiled JAR file:
    ```sh
    java -jar main.jar
    ```

### Option 3: Using an Online Playground
1.  Go to [Kotlin Playground](https://play.kotlinlang.org/).
2.  Paste the code into the editor.
3.  Click the "Run" button.

## Expected Output

When you run the program, it will create a few employee objects, calculate their salaries, store them in a map, and then print a formatted report.

```
--- Employee Salary Report ---
Employee: Alice, Total Salary: 85,000.00
Employee: Bob, Total Salary: 82,500.00
Employee: Charlie, Total Salary: 40,000.00
Employee: Diana, Total Salary: 27,000.00
```

## File Structure

```
.
└── main.kt
```

- `main.kt`: The main source file containing the `Employee` classes and the `main` function to run the demonstration.
