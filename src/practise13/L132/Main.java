package practise13.L132;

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

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        Sorter.quickSort(students, comparator);

        System.out.println("After sorting:");
        printStudents(students);
    }

    private static void printStudents(Student[] students) {
        for (Student student : students) {
            System.out.println("Name: " + student.getName() + ", GPA: " + student.getGPA());
        }
    }
}
