# Student Management System (CIS 18A Final Project)

**Author:** Seiglinde Lewing  
**Course:** CIS 18A – Java Programming Objects  

## Overview
A desktop Java Swing application built to help teachers and school administrators record student test scores, calculate grade averages, assign final grades, and monitor class statistics in real time.

## Key Features
* **Academic Level Grading:** Tracks both Undergraduate (`A`, `B`, `F` letter grades) and Graduate (`Pass`/`Fail` at an 85.0% threshold) records using object-oriented inheritance and method overriding.
* **Record Management:** Displays all saved students inside a scrollable output window, supports case-insensitive name searches via the `Searchable` interface, and allows one-click deletion.
* **Input Protection:** Prevents crashes from blank names or non-numeric score entries by displaying `JOptionPane` alert dialogs.
* **Live Class Statistics:** Recalculates total enrolled students and the overall class average automatically after every addition or removal.
* **Custom Visual Design:** Pairs organized Swing layouts (`BorderLayout`, `GridLayout`, `FlowLayout`) with a custom Java2D header banner, coordinated colors, and clean typography.

## Development Stages
1. **Console Prototype:** Built with `Scanner` and six parallel `ArrayList` collections to track names, three test scores, averages, and grades.
2. **Inheritance & Polymorphism:** Consolidated data into a `Student` superclass with `Undergrad` and `Grad` subclasses stored in one polymorphic list.
3. **Interface Integration:** Added the `Searchable` contract (`matches(String keyword)`) so student objects handle their own search logic.
4. **Initial Graphical Window:** Replaced console prompts with a basic `JFrame`, `JPanel`, text inputs, and buttons.
5. **Functional Swing Layout:** Organized controls with layout managers, added Search and Delete buttons, and implemented `try-catch` validation.
6. **Final Enhanced GUI (`StudentManagementEnhancedGUI.java`):** Introduced Java2D graphics, custom colors, updated fonts, and the live bottom statistics bar.

## How to Run
1. Download `StudentManagementEnhancedGUI.java` from this repository.
2. Open the file in **Eclipse** (or another Java IDE) and click **Run**, or compile and launch it via terminal:
   ```bash
   javac StudentManagementEnhancedGUI.java
   java StudentManagementEnhancedGUI
   ```

## Verified Test Scenarios
* Adding Undergraduate and Graduate scores and confirming live average and statistics updates.
* Verifying Graduate `Pass` and `Fail` grade thresholds.
* Viewing all stored student records cleanly in the display area.
* Searching for students without case sensitivity and deleting existing records.
* Triggering validation popups when names are left blank or letters are entered into score fields.

## Application Screenshots
### 1. Starting Enhanced Window
![GUI Screenshot 1](GUI%20-%20Screenshot%201%20.png)

### 2. Adding Undergraduate Student
![GUI Screenshot 2](GUI%20-%20Screenshot%202.png)

### 3. Adding Graduate Student & Updating Live Stats
![GUI Screenshot 3](GUI%20-%20Screenshot%203.png)

### 4. Viewing All Student Records
![GUI Screenshot 4](GUI%20-%20Screenshot%204.png)

### 5. Case-Insensitive Student Search
![GUI Screenshot 5](GUI%20-%20Screenshot%205.png)

### 6. Deleting a Record & Recalculating Stats
![GUI Screenshot 6](GUI%20-%20Screenshot%206.png)

### 7. Input Validation Popup Dialog
![GUI Screenshot 7](GUI%20-%20Screenshot%207.png)
