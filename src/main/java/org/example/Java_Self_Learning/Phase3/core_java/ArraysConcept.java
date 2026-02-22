package org.example.Java_Self_Learning.Phase3.core_java;

import java.util.Arrays;

// Definition: An array is a container object that holds a fixed number of values of a single type.
// Key Characteristics:
// 1. Fixed Size: Once created, the size cannot be changed.
// 2. Homogeneous: All elements must be of the same type.
// 3. Object: In Java, arrays are objects. They are dynamically created.
// 4. Implements Interfaces: Cloneable and Serializable.

// In simple words: An array is like a row of boxes, where each box can hold one item. All items must be of the same type (e.g., all numbers or all words).

public class ArraysConcept {
    public static void main(String[] args) {
        // --- 1. Array Declaration & Initialization ---
        int[] numbers = new int[5]; // Default values are 0
        numbers[0] = 10;
        numbers[1] = 20;

        String[] fruits = {"Apple", "Banana", "Cherry"}; // Array literal

        // --- 2. Arrays are Objects ---
        System.out.println("Is array an object? " + (numbers instanceof Object)); // true
        System.out.println("Array Class Name: " + numbers.getClass().getName()); // [I (means array of integers)

        // --- 3. java.util.Arrays Utility Class ---
        // Sorting
        int[] unsorted = {5, 2, 9, 1, 6};
        Arrays.sort(unsorted);
        System.out.println("\nSorted Array: " + Arrays.toString(unsorted)); // [1, 2, 5, 6, 9]

        // Binary Search (Array must be sorted first)
        int index = Arrays.binarySearch(unsorted, 5);
        System.out.println("Index of 5: " + index); // 2

        // Filling an array
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 7);
        System.out.println("Filled Array: " + Arrays.toString(filledArray)); // [7, 7, 7, 7, 7]

        // Copying an array
        int[] copy = Arrays.copyOf(unsorted, unsorted.length);
        System.out.println("Copied Array: " + Arrays.toString(copy));

        // --- 4. Multidimensional Arrays ---
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("\nMatrix Element [1][2]: " + matrix[1][2]); // 6

        // --- 5. Jagged Arrays (Arrays with different column sizes) ---
        int[][] jagged = new int[3][];
        jagged[0] = new int[2]; // First row has 2 columns
        jagged[1] = new int[4]; // Second row has 4 columns
        jagged[2] = new int[1]; // Third row has 1 column

        jagged[0][0] = 10;
        jagged[1][3] = 20;
        System.out.println("Jagged Array Element: " + jagged[1][3]); // 20
    }
}
