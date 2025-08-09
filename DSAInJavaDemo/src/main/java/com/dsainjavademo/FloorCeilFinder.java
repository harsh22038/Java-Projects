package com.dsainjavademo;
import java.util.*;

public class FloorCeilFinder {

    static void findFloorCeil(int[] arr, int key) {
        int low = 0, high = arr.length - 1;
        int floor = -1, ceil = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < key) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Floor: " + (floor == -1 ? "None" : floor));
        System.out.println("Ceil: " + (ceil == -1 ? "None" : ceil));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements in sorted order:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter number to find floor and ceil: ");
        int key = sc.nextInt();

        findFloorCeil(arr, key);
        sc.close();
    }
}
