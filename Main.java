public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aigerim Sadykova", "S1001", "Computer Science");
        Student s2 = new Student("Daniyar Omarov", "S1002", "Data Science");
        Student s3 = new Student("Madina Bekova", "S1003", "Software Engineering");
        Student s4 = new Student("Arman Tulegenov", "S1004", "Computer Science");
        Student s5 = new Student("Aruzhan Nurlanova", "S1005", "Cybersecurity");

        System.out.println("--- Students (before) ---");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        s1.updateGPA(3.8);
        s1.addCredits(60);
        s2.updateGPA(3.5);
        s2.addCredits(45);
        s3.updateGPA(2.9);
        s3.addCredits(30);
        s4.updateGPA(3.2);
        s4.addCredits(75);
        s5.updateGPA(3.9);
        s5.addCredits(15);
        s5.addCredits(20);

        System.out.println("\n--- Students (after) ---");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 6);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        System.out.println("\n--- Course ---");
        System.out.println(course);
        Student highest = course.highestCreditStudent();
        System.out.println("Highest credit student: " + highest.getName()
                + " with " + highest.getCredits() + " credits");
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        Student[] all = {s1, s2, s3, s4, s5};
        System.out.println("\n--- Array processing ---");
        Student top = getTopStudent(all);
        System.out.println("Top student: " + top.getName() + " (GPA " + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));

        System.out.println("\n--- Error tests ---");
        s3.updateGPA(5.0);
        s3.addCredits(-10);
        course.addStudent(s3, 10);
        course.addStudent(null, 2);
        System.out.println(s3);

        Course empty = new Course("Empty", "Nobody", 3);
        System.out.println("Empty course average: " + empty.courseAverageGPA());
        System.out.println("Empty course highest: " + empty.highestCreditStudent());
    }
}
