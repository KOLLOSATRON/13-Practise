package practise13.L133;

import java.util.ArrayList; // Импорт для использования ArrayList
import java.util.List;

public class MergeSorter {
    public List<Student> mergeAndSort(List<Student> list1, List<Student> list2) {
        List<Student> mergedList = mergeLists(list1, list2);
        return mergeSort(mergedList);
    }

    private List<Student> mergeLists(List<Student> list1, List<Student> list2) {
        List<Student> mergedList = new ArrayList<>(list1);
        mergedList.addAll(list2);
        return mergedList;
    }

    private List<Student> mergeSort(List<Student> list) {
        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;
        List<Student> leftHalf = mergeSort(list.subList(0, mid));
        List<Student> rightHalf = mergeSort(list.subList(mid, list.size()));

        return merge(leftHalf, rightHalf);
    }

    private List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getGPA() <= right.get(j).getGPA()) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // Добавляем оставшиеся элементы
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));

        return result;
    }
}

