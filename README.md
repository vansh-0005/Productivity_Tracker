# Daily Productivity Tracker

## Overview
This is a simple console app to track daily productivity.  
It lets you log your mood, hours studied, and main distraction.  
At the end of the week, it analyzes entries to give best/worst day, average hours, and most frequent distraction.

## Features
- Add daily entry (Mood, Hours, Distraction)
- Show all entries saved so far
- Analyze weekly trend:
  - Best day & worst day based on productivity score
  - Most frequent distraction
  - Average hours studied
- Calculates a productivity score per entry
- Modular structure: model, services, utils

## Technologies / Tools Used
- Java (core)
- File I/O (`data/results.txt`)
- Scanner for input
- Modular coding with folders: model, services, utils

## Steps to Install & Run
1.Open Terminal / Command Prompt
    Navigate to the root folder of the project, where you see src/, data/, README.md, etc.
    Example on Mac/Linux:
        cd /path/to/ProductivityTracker
    Example on Windows:
        cd C:\Users\YourName\Downloads\ProductivityTracker
2.Compile all Java files
    Since the project is modular with model, services, and utils packages, 
        you need to compile all .java files together.
    Use this command in terminal:
        javac -d bin src/model/*.java src/services/*.java src/utils/*.java src/MainApp.java
 Explanation:
    javac → Java compiler
    -d bin → store all .class files in a separate bin/ folder (keeps things clean)
    src/model/*.java src/services/*.java src/utils/*.java src/MainApp.java → compiles all Java files across the modular folders

3.Run the program
    After successful compilation, run the main application:
        java -cp bin MainApp
Explanation:
    -cp bin → tells Java to look in the bin folder for compiled classes
    MainApp → the main entry point of the program

Notes
    When you first run, results.txt will be automatically created inside the data/ folder.
    If there’s any folder missing (bin or data), the program or compiler will create it automatically.

```bash
javac -d bin src/model/*.java src/services/*.java src/utils/*.java src/MainApp.java
