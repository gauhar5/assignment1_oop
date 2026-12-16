public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        gpa = 0.0;
        credits = 0;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getMajor() { return major; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }

    public void setName(String name) {
        if (name == null || name.equals("")) {
            System.out.println("Error: name can't be empty");
        } else {
            this.name = name;
        }
    }

    public void setId(String id) {
        if (id == null || id.equals("")) {
            System.out.println("Error: id can't be empty");
        } else {
            this.id = id;
        }
    }

    public void setMajor(String major) {
        if (major == null || major.equals("")) {
            System.out.println("Error: major can't be empty");
        } else {
            this.major = major;
        }
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Error: GPA must be from 0.0 to 4.0, you gave " + gpa);
        } else {
            this.gpa = gpa;
        }
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Error: credits can't be negative, you gave " + credits);
        } else {
            this.credits = credits;
        }
    }

    public void addCredits(int c) {
        if (c <= 0) {
            System.out.println("Error: can only add positive credits, you gave " + c);
        } else {
            credits += c;
        }
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Major: " + major
                + ", GPA: " + gpa + ", Credits: " + credits;
    }
}
