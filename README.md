# Student Management System (Java Swing GUI)

A desktop Java Swing application for managing undergraduate and graduate student test scores, calculating averages and grades, and tracking real-time class statistics.

## Features
* **Undergraduate & Graduate Support:** Calculates letter grades (`A`, `B`, `F`) for undergraduates and `Pass`/`Fail` grades (85.0% threshold) for graduate students using OOP inheritance and polymorphism.
* **Search & Delete:** Case-insensitive student search via the `Searchable` interface and one-click record deletion.
* **Custom Java2D Header & Styling:** Features a custom `Graphics2D` title banner, coordinated color palette, and `SansSerif`/`Monospaced` typography.
* **Live Statistics Panel:** Automatically updates total student count and overall class average whenever records are added or removed.
* **Input Validation:** Protects against blank names and non-numeric test scores with user-friendly `JOptionPane` dialogs.

## Project Evolution
1. `studentmanagementsys.java` — Console application using `Scanner` and parallel `ArrayList` collections.
2. `StudentManagementInheritance.java` — Refactored into a `Student` superclass with `Undergrad` and `Grad` subclasses.
3. `StudentManagementInterface.java` — Added the `Searchable` interface for encapsulated keyword matching.
4. `StudentManagementGUI.java` — Initial Java Swing graphical interface.
5. `StudentManagementFuntionalGUI.java` — Added layout managers, `Search`/`Delete` buttons, and `try-catch` input validation.
6. `StudentManagementEnhancedGUI.java` — Final version with Java2D graphics, custom colors, custom fonts, and a live statistics bar.

## How to Run
1. Download or clone this repository.
2. Open `StudentManagementEnhancedGUI.java` in **Eclipse** (or any Java IDE) and click **Run**, or compile and run from the terminal:
   ```bash
   javac StudentManagementEnhancedGUI.java
   java StudentManagementEnhancedGUI
   ```

## Application Screenshots
### Screenshot 1
![GUI Screenshot 1](GUI%20-%20Screenshot%201%20.png)

### Screenshot 2
![GUI Screenshot 2](GUI%20-%20Screenshot%202.png)

### Screenshot 3
![GUI Screenshot 3](GUI%20-%20Screenshot%203.png)

### Screenshot 4
![GUI Screenshot 4](GUI%20-%20Screenshot%204.png)

### Screenshot 5
![GUI Screenshot 5](GUI%20-%20Screenshot%205.png)

### Screenshot 6
![GUI Screenshot 6](GUI%20-%20Screenshot%206.png)

### Screenshot 7
![GUI Screenshot 7](GUI%20-%20Screenshot%207.png)
