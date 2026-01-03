package pacet;

import java.util.Objects;

public abstract class Person {
    protected int id;
    protected String name;
    protected String surname;
    protected static int id_gen = 1;

    public Person(String name, String surname) {
        this.id = id_gen++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() { return id; }

    public abstract String getInfo();

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        Person p = (Person)o;
        return id == p.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
