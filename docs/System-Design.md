System Design

1. System Overview

The Student Management System is a Java console application designed to manage student records.

Users interact with the application through a menu displayed in the console.

2. System Architecture

The system is organized into the following main components:

- Main.java: Handles the main program flow, menu display, and student management operations.
- Student.java: Represents a student and stores student information.
- students.txt: Stores student records for data persistence.

3. Functional Design

The system provides six menu options:

Option| Function| Description
1| Add Student| Adds a new student record.
2| View Students| Displays all student records.
3| Search Student| Searches for a student using an ID.
4| Update Student| Modifies an existing student record.
5| Delete Student| Removes a student record.
6| Exit| Ends the application.

4. Data Design

Each student record contains three main fields:

Field| Data Type| Description
ID| String| Unique student identifier
Name| String| Student name
Age| Integer| Student age

The student records are stored in a text file named "students.txt".

5. Program Flow

1. Start the application.
2. Load existing student records from the data file.
3. Display the main menu.
4. Receive the user's menu selection.
5. Execute the selected operation.
6. Save changes when student records are modified.
7. Return to the main menu or exit the application.

6. Data Storage Design

The application uses file input and output operations to save student information.

When the application starts, it loads previously saved records.

When records are added, updated, or deleted, the changes are saved to the text file.

7. Design Summary

The system uses a simple modular structure to separate student data from the main program operations.

This design makes the program easier to understand, maintain, and extend in the future.
