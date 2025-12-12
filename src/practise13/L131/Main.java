package practise13.L131;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 3),
                new Student("Bob", 1),
                new Student("Charlie", 2),
                new Student("Diana", 4)
        };

        System.out.println("Before sorting:");
        printStudents(students);

        Sorter.insertionSort(students);

        System.out.println("After sorting:");
        printStudents(students);
    }

    private static void printStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("Name: " + student.getName() + ", ID: " + student.getIDNumber());
        }
    }
}
