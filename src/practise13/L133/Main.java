package practise13.L133;

import java.util.ArrayList; // Импорт для использования ArrayList
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> list1 = new ArrayList<>(Arrays.asList(
                new Student("Alice", 3.5),
                new Student("Bob", 2.8),
                new Student("Charlie", 3.9)
        ));

        List<Student> list2 = new ArrayList<>(Arrays.asList(
                new Student("Diana", 3.1),
                new Student("Eva", 3.7)
        ));

        MergeSorter sorter = new MergeSorter();
        List<Student> sortedList = sorter.mergeAndSort(list1, list2);

        System.out.println("Merged and sorted list:");
        for (Student student : sortedList) {
            System.out.println(student);
        }
    }
}


