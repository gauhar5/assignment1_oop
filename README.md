# assignment1_oop
A. Project Overview

This project is a small student management system written in Java. It has two classes, Student and Course, and a Main class that tests them.

Student stores the data of one student (name, id, major, GPA, credits).
Course stores a course name, an instructor, and an array of Student objects.
Main creates students, changes their GPA and credits, puts them into a course, and processes an array of students with three static methods.

Topics from class used in this project:

Data types and variables: String, int, double, boolean
Conditions: if statements for checking invalid data and for isHonors()
Loops: for loops to go through the arrays
Arrays: Student[] inside Course and in Main
Classes and objects: constructors, methods and data fields
Encapsulation: private fields with getters and setters
Composition: a Course contains Student objects
B. Class Descriptions
Student
Field	Type	Meaning
name	String	full name
id	String	student ID
major	String	academic program
gpa	double	current GPA
credits	int	total earned credits

Constructor: Student(String name, String id, String major) sets the three values and starts gpa = 0.0 and credits = 0.

Methods:

Getters and setters for all fields. The setters check the data (for example GPA must be 0.0 to 4.0, credits cannot be negative, text cannot be empty).
addCredits(int c) adds c to the credits (only if c > 0).
updateGPA(double newGPA) sets the GPA (only if it is valid).
isHonors() returns true if GPA is 3.5 or higher.
toString() returns the student's information as text.
Course

Fields: courseName, instructor, and students[] (an array of Student).

Constructor: Course(String courseName, String instructor, int size) creates the array with the given size.

Methods:

addStudent(Student s, int index) puts a student into the array. It prints an error if the index is out of range or the student is null.
courseAverageGPA() returns the average GPA of the students in the course (empty slots are skipped; returns 0.0 if the course is empty).
highestCreditStudent() returns the student with the most credits (or null if there are none).
toString() returns a summary of the course and its students.

Composition: Course has an array of Student objects. The students are created in Main and added to the course, and Course uses their public methods (getGpa(), getCredits()) to do its calculations.

Main (static methods)
Student getTopStudent(Student[] arr) returns the student with the highest GPA.
int countHonors(Student[] arr) counts students with GPA >= 3.5.
int totalCredits(Student[] arr) adds up all credits.
C. How to Compile and Run
cd src
javac *.java
java Main
D. Screenshots

Add your own screenshots to docs/screenshots/ and link them here.

Program output part 1 Students before and after changing GPA and credits.

Program output part 2 Course summary, highest credit student and average GPA.

Program output part 3 Array processing results and error handling tests.

E. Reflection

WRITE THIS IN YOUR OWN WORDS (1-2 paragraphs). Talk about:

what you learned (classes, objects, arrays of objects, composition)
what was difficult for you (for example null slots in the array, or checking the index)
why encapsulation is useful (private fields, setters that check the data)
