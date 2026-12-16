# assignment1_oop
A. Project Overview
This project, which is a small student management system, has two classes, Student and Course, and a Main class that tests them.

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
Fields: name, id, major, gpa, credits

Constructor: Student(String name, String id, String major) sets the three values and starts gpa = 0.0 and credits = 0.

Methods:
Getters and setters for all fields. The setters check the data (for example GPA must be 0.0 to 4.0, credits cannot be negative, text cannot be empty).
addCredits(int c) adds c to the credits (only if c > 0).
updateGPA(double newGPA) sets the GPA (only if it is valid).
isHonors() returns true if GPA is 3.5 or higher.
toString() returns the student's information as text.

Course
Fields: courseName, instructor, and students[] (an array of Student)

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
I uploaded pdf files with screenshots and uml diagram, separately

E. Reflection
In this assignment I learned how to build a program from classes. I practiced writing a class with private fields, a constructor, getters and setters, and then creating objects from it in Main. I also learned how an array can hold objects, and how composition works: the Course class has an array of Student objects and uses their methods to find the average GPA and the student with the most credits.
The hardest part was handling errors. An array slot can be null if no student was added there, so my methods crashed until I added checks for it. I also had to check wrong indexes and invalid data like a GPA above 4.0. Encapsulation helped with this, because the fields are private and the setters check the data in one place, so nobody can put a wrong value into a Student by accident. It also keeps the code easier to read, since each class has its own job.
