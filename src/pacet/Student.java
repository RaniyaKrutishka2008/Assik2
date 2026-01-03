package pacet;

public class Student extends Person {
    private double gpa;

    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    public double getGpa() { return gpa; }

    @Override
    public String getInfo() {
        return "Student #" + id + ": " + name + " " + surname + " GPA: " + gpa;
    }
}
