package com.dsainjavademo;

public class SearchingDSA {
	
	    public static void main(String[] args) {
	        int[] arr = {2, 3, 4, 10, 7, 20}; 
	        int key = 3;                    

	        int index = binarySearch(arr, key);

	        if (index == -1)
	            System.out.println("Not found");
	        else
	            System.out.println("Found at index: " + index);
	    }

	    static int binarySearch(int[] arr, int key) {
	        int low = 0, high = arr.length - 1;

	        while (low <= high) 
	        {
	            int mid = low+ (high - low) / 2;

	            if (arr[mid] == key)
	                return mid;
	            else if (arr[mid] < key)
	                low = mid + 1;
	            else
	                high = mid - 1;
	        }
	        return -1;

	 }
  }
	
	


