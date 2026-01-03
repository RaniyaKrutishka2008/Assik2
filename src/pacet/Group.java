package pacet;

import java.util.ArrayList;
import java.util.Comparator;

public class Group {
    private String name;
    private ArrayList<Student> students = new ArrayList<>();

    public Group(String name) { this.name = name; }

    public void enroll(Student s) { students.add(s); }

    public boolean remove(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public Student find(int id) {
        for(Student s : students)
            if(s.getId()==id) return s;
        return null;
    }

    public void sortByGpa() {
        students.sort(Comparator.comparingDouble(Student::getGpa).reversed());
    }

    public ArrayList<Student> getStudents() { return students; }

    @Override
    public String toString() {
        return "Group: "+name+" Students: "+students.size();
    }
}


