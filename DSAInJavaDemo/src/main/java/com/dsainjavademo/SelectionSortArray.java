package com.dsainjavademo;
import java.util.Scanner;

public class SelectionSortArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) { // FIXED: was 3n
            arr[i] = scanner.nextInt();
        }

        // Selection Sort
        for (int i = 0; i < arr.length - 1; i++) { // FIXED: was <=
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) { // FIXED: compare arr[j]
                    minIndex = j;
                }
            }

            // Swap
            int t = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = t;
        }

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
