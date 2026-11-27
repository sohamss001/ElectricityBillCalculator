# PowerCalc - Electricity Bill Calculator

A simple desktop Electricity Bill Calculator built with **Java Swing**. The application provides a graphical interface for entering a customer's name and electricity consumption, calculating the bill using sample unit-rate slabs, and displaying a bill summary.

## Features

- Graphical user interface built with Java Swing.
- Customer name and consumed-units input fields.
- Bill calculation using three progressive unit slabs.
- Bill summary showing the customer, units consumed, each slab amount, and total amount.
- Input validation for missing details, negative units, and non-numeric input.
- **Clear** button to reset the form.
- Custom dark theme, gradient header, and rounded cards.

## Requirements

- Java Development Kit (JDK) installed.
- EditPlus or another Java editor (optional).
- Windows, macOS, or Linux with a graphical desktop environment.

The program uses standard Java libraries only; no external libraries are required.

## Project file

```text
ElectricityBillCalculator.java
```

The source file contains the complete application. Keep the filename exactly as shown because the public class is named `ElectricityBillCalculator`.

## Electricity rates used

The program uses the following **sample rates** for demonstration:

| Consumption slab | Rate |
|---|---:|
| First 100 units | Rs. 1.50 per unit |
| Next 100 units (101-200) | Rs. 2.50 per unit |
| Units above 200 | Rs. 4.00 per unit |

These values are hard-coded for this educational project. They are **not official electricity-provider tariffs** and do not include taxes, fixed charges, meter charges, or other fees.

## How the bill is calculated

The calculation is progressive: each rate applies only to the units within its slab.

For example, if a customer consumes **250 units**:

| Slab | Calculation | Amount |
|---|---:|---:|
| First 100 units | 100 x Rs. 1.50 | Rs. 150.00 |
| Next 100 units | 100 x Rs. 2.50 | Rs. 250.00 |
| Above 200 units | 50 x Rs. 4.00 | Rs. 200.00 |
| **Total** | | **Rs. 600.00** |

## Compile and run using Command Prompt

1. Save `ElectricityBillCalculator.java` in a folder.
2. Open Command Prompt or a terminal in that folder.
3. Compile the source file:

   ```bash
   javac ElectricityBillCalculator.java
   ```

4. Run the application:

   ```bash
   java ElectricityBillCalculator
   ```

A separate graphical application window should open. Run the `java` command from the same folder where the compiled class file is created.

## Compile and run in EditPlus

1. Open `ElectricityBillCalculator.java` in EditPlus.
2. Confirm that the JDK `bin` folder is added to the system `PATH`. Alternatively, use the full path to `javac.exe` and `java.exe` in the tool configuration.
3. To configure compilation, open **Tools -> Configure User Tools -> Add Tool** and choose **Program**:
   - **Menu text:** Compile Java
   - **Command:** `javac` (or the full path to `javac.exe`)
   - **Argument:** `$(FilePath)`
   - **Initial directory:** `$(FileDir)`
   - Enable **Capture output**.
4. Add another **Program** tool for running:
   - **Menu text:** Run Java
   - **Command:** `java` (or the full path to `java.exe`)
   - **Argument:** `$(FileNameNoExt)`
   - **Initial directory:** `$(FileDir)`
   - Disable **Capture output** so the GUI application can open normally.
5. Save the tool settings. Use **Tools -> Compile Java** first, then **Tools -> Run Java**.

EditPlus menu labels may vary slightly by version. If EditPlus cannot find `javac` or `java`, configure the full executable path from your installed JDK's `bin` directory.

## Input validation

- Both the customer name and units are required.
- Units must be a whole number (for example, `250`).
- Negative or non-numeric unit values are rejected with an error message.
- Zero units are accepted and produce a zero bill.

## Technologies and Java concepts

- **Java Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JTextArea`, `JButton`, and `JOptionPane`.
- **Event handling:** `ActionListener` and `ActionEvent`.
- **Layout managers:** `BorderLayout`, `GridLayout`, and `BoxLayout`.
- **Custom UI drawing:** `Graphics2D`, `GradientPaint`, and rounded panels.
- **Calculation and validation:** arithmetic, `Math` methods, and `try-catch` exception handling.

\newpage

## Troubleshooting

**`javac` is not recognized**  
Install a JDK and add its `bin` directory to the system `PATH`, or configure EditPlus with the full path to `javac.exe`.

**`java` is not recognized**  
Add the JDK `bin` directory to `PATH`, or configure EditPlus with the full path to `java.exe`.

**Could not find or load main class**  
Run the command from the folder containing `ElectricityBillCalculator.class`, and use the exact class name `ElectricityBillCalculator` without `.java` or `.class`.

**The window does not appear**  
Run the program in a desktop environment that supports graphical applications. A headless terminal/server session cannot display a Swing window.

## Future improvements

Possible additions include configurable tariff rates, fixed charges and taxes, bill printing, and customer billing history.

---

**Project:** Electricity Bill Calculator | **Language:** Java | **GUI:** Java Swing  
**Main class:** `ElectricityBillCalculator`
