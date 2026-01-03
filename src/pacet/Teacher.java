package pacet;

public class Teacher extends Person {
    private String subject;

    public Teacher(String name, String surname, String subject) {
        super(name, surname);
        this.subject = subject;
    }

    @Override
    public String getInfo() {
        return "Teacher #" + id + ": " + name + " " + surname + " Subject: " + subject;
    }
}
