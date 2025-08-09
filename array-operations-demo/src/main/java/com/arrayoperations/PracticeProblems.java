package com.arrayoperations;
import java.util.*;
public class PracticeProblems {
	//In this code, we will perform the following computer science problems 
	
	//Example: Find max subarray sum(kardane's algorithm)
	public static int maxSubArraySum(int[] arr) {
		int maxsum=arr[0];
		int currentSum=arr[0];
		for(int i=1;i<arr.length;i++) {
			currentSum=Math.max(arr[i],currentSum+arr[i]);
			maxsum=Math.max(maxsum,currentSum);	
		}
		return maxsum;
	}
    	
    // 1. Sort an array by its parity (even first, then odd)
    public static int[] sortByParity(int[] nums) {
        int[] result = new int[nums.length];
        int start = 0, end = nums.length - 1;
        for (int num : nums) {
            if (num % 2 == 0) result[start++] = num;
            else result[end--] = num;
        }
        return result;
    }

    // 2. Move zeros to the end while maintaining order of non-zero elements
    public static void moveZeroes(int[] nums) {
        int index = 0;
        for (int num : nums) {
            if (num != 0) nums[index++] = num;
        }
        while (index < nums.length) {
            nums[index++] = 0;
        }
    }

    // 3. Check and print duplicate elements in an array
    public static void printDuplicates(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("Duplicates: " + duplicates);
    }

    // 4. Single number (appears once, others appear twice)
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    // 5. Running sum of 1D array
    public static int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }
    
    // 6. Shuffle the array (Fisher–Yates algorithm)
    public static void shuffleArray(int[] nums) {
        Random rand = new Random();
        for (int i = nums.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    // 7. Remove duplicates from a sorted array
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int index = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[index++] = nums[i];
            }
        }
        return index;
    }
    
    // 8. Create array of colors and sort each color as matrix elements
    public static void sortColorsAsMatrix(String[] colors, int rows, int cols) {
        Arrays.sort(colors);
        String[][] matrix = new String[rows][cols];
        int k = 0;
        System.out.println("Sorted color matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (k < colors.length) {
                    matrix[i][j] = colors[k++];
                    System.out.print(matrix[i][j] + "\t");
                } else {
                    System.out.print("-\t");
                }
            }
            System.out.println();
        }
    }
    
    // Utility method to print integer arrays
    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }

    public static void main(String[] args) {
    	
    	int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
    	System.out.print("Max sub array sum: "+maxSubArraySum(arr));
    	
        int[] arr1 = {3, 1, 2, 4};
        System.out.print(" Sorted Array:");
        printArray(sortByParity(arr1));

        int[] arr2 = {3,2,1,0,0,1,5,7};
        System.out.print("Moving Zeros to the end while maintaining the order of non-zero elements: ");
        moveZeroes(arr2);
        printArray(arr2);

        int[] arr3 = {1, 2, 3, 2, 4, 1};
        printDuplicates(arr3);

        int[] arr4 = {2, 2, 1, 4, 1};
        System.out.println("Single number: " + singleNumber(arr4));

        int[] arr5 = {1, 2, 3, 4};
        printArray(runningSum(arr5));
        
        int[] arr6 = {1, 2, 3, 4, 5};
        shuffleArray(arr6);
        System.out.print("Shuffled array: ");
        printArray(arr6);


        int[] arr7 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int len = removeDuplicates(arr7);
        System.out.print("After removing duplicates: ");
        for (int i = 0; i < len; i++) {
            System.out.print(arr7[i] + " ");
        }
        System.out.println();
        
        String[] colors = {"Red", "Blue", "Green", "Yellow", "Orange", "Purple"};
        sortColorsAsMatrix(colors,2,3);

    }
}


