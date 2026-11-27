# Student Registration System (Java Swing)

A desktop GUI project for the OOP GUI Application activity. It demonstrates Java Swing components, AWT layout managers, and event handling in one student registration form.

## Features

- Collects name, student ID, email, optional phone number, gender, course, and academic year.
- Checks required fields, email format, optional phone format, and duplicate student IDs.
- Adds successful registrations to a table during the current run.
- Provides **Clear Form** and **Exit** buttons.
- Uses `BorderLayout`, `GridBagLayout`, and `FlowLayout`.
- Uses button action listeners and Swing dialogs for event handling and feedback.

> Data is kept in memory only. Closing the application clears the table; there is no database or file storage.

## Requirements

- JDK 8 or later
- Windows, macOS, or Linux desktop with a graphical environment

## Run the application

Open a terminal in this folder and run:

```bash
javac StudentRegistrationSystem.java
java StudentRegistrationSystem
```

On Windows PowerShell, the same commands work in the project folder. No external libraries are required.

## How to use

1. Enter a full name, student ID, and valid email address.
2. Optionally enter a phone number and select a gender.
3. Choose a course and academic year.
4. Click **Register Student**. The app validates the input, shows a confirmation dialog, and adds the student to the table.
5. Use **Clear Form** to reset the fields or **Exit** to close the app.

## Expected output

A window titled **Student Registration System** opens. It shows a form with the student detail fields, gender options, course and year drop-down lists, and **Register Student**, **Clear Form**, and **Exit** buttons. An empty registered-students table appears below the form.

After valid details are submitted, a **Registration successful** dialog appears and a row is added to the table with the student's ID, name, email, course, and year. Missing required values, invalid email/phone formats, or a duplicate student ID produce a warning dialog instead.

For the activity's screenshot PDF, launch the program, enter sample data, click **Register Student**, then capture the app showing the confirmation dialog and registered-students row. Save or print that screenshot as a PDF. Include this source and README in the code ZIP.

## Concepts used

- **Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JRadioButton`, `JComboBox`, `JButton`, `JTable`, `JScrollPane`, and `JOptionPane`.
- **AWT:** `BorderLayout`, `GridBagLayout`, `FlowLayout`, colors, fonts, and event classes.
- **Event handling:** `ActionListener` callbacks for Register, Clear Form, and Exit.
- **Input validation:** required fields, email and phone patterns, and unique student ID within the active session.
