package practise13.L134;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 3.5),
                new Student("Bob", 2.8),
                new Student("Charlie", 3.9),
                new Student("Diana", 3.1)
        };

        System.out.println("Before sorting:");
        printStudents(students);

        Sorter.sortStudents(students); // Сортируем студентов

        System.out.println("After sorting:");
        printStudents(students);
    }

    private static void printStudents(Student[] students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
