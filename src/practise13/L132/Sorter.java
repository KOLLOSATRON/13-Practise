package practise13.L132;

import java.util.Arrays;
import java.util.Comparator;

public class Sorter {
    public static void quickSort(Student[] students, Comparator<Student> comparator) {
        quickSort(students, 0, students.length - 1, comparator);
    }

    private static void quickSort(Student[] students, int low, int high, Comparator<Student> comparator) {
        if (low < high) {
            int pi = partition(students, low, high, comparator);
            quickSort(students, low, pi - 1, comparator);
            quickSort(students, pi + 1, high, comparator);
        }
    }

    private static int partition(Student[] students, int low, int high, Comparator<Student> comparator) {
        Student pivot = students[high]; // Опорный элемент
        int i = (low - 1); // Индекс меньшего элемента
        for (int j = low; j < high; j++) {
            if (comparator.compare(students[j], pivot) < 0) {
                i++;
                // Обмен students[i] и students[j]
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }
        // Обмен students[i + 1] и students[high] (или pivot)
        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }
}

