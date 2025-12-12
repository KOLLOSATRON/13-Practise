package practise13.L134;

public class Student implements Comparable<Student> {
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGPA() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        // Сравнение по GPA в порядке убывания
        return Double.compare(other.gpa, this.gpa);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", GPA: " + gpa;
    }
}
