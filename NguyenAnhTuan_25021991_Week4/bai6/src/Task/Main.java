package Task;

import java.util.Arrays;

import Task.model.*;

public class Main {
    public static void main(String[] args) {
        Integer[] intArray = { 5, 1, 3, 2 };
        ArrayUtils.bubbleSort(intArray);
        for (int i : intArray)
            System.out.print(i + " ");
        System.out.println();

        String[] strArray = { "Java", "C++", "Python" };
        ArrayUtils.bubbleSort(strArray);
        for (String s : strArray)
            System.out.print(s + " ");
        System.out.println();

        Student[] students = {
                new Student("001", "Alice", 3.8),
                new Student("002", "Bob", 3.5),
                new Student("003", "Cherki", 3.9)
        };
        ArrayUtils.bubbleSort(students);
        System.out.println(Arrays.toString(students));
    }
}