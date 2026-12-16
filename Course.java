public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size <= 0) {
            System.out.println("Error: size must be positive, using 1");
            size = 1;
        }
        students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: student is null");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: bad index " + index + ", must be 0 to " + (students.length - 1));
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    public String toString() {
        String result = "Course: " + courseName + ", Instructor: " + instructor + "\n";
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result += "  " + students[i] + "\n";
            }
        }
        return result;
    }
}
