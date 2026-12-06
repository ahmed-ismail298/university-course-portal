# University Course Registration & Grading Portal

A console application in Java for managing students and professors, enrolling them in courses, and recording exam and lab project grades.

## Features
- Add students (name, university ID, email, GPA) and professors (name, ID, email, department)
- Add or drop course codes for any student or professor
- Record exam scores and lab projects, with a late penalty per day for labs
- View all people and grades, with pass/fail based on a 60% threshold
- Input validation: negative IDs, duplicate IDs, invalid emails, and out-of-range GPAs or scores are rejected with a clear message

## Design
- `Person` is an abstract base class, extended by `Student` and `Professor`
- `Gradable` is an interface implemented by `Exam` and `LabProject`
- Errors are handled with `IllegalArgumentException` and `NumberFormatException`

## Limitations
Data is stored in memory only. Records are lost when the program exits.

## How to run
1. Compile: `javac *.java`
2. Run: `java CoursePortal`
