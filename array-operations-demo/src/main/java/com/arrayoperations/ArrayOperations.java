package com.arrayoperations;

public class ArrayOperations {
	//Printing the array in java using the for loop
	public static void printArray(int[] arr) {
		for(int j:arr) {
			System.out.print(j+"  ");
			
		}
		System.out.println();
	}
	//Reversing the array in java using While loop
	public static void reverseArray(int[] arr){
		int left=0,right=arr.length-1;
	    while(left<right)
	    {
	    	int temp = arr[left];
	    	arr[left++] = arr[right];
	    	arr[right--] = temp;  
	    }
		
	}
	
	//Rotating the Array in java using for loop
	public static void rotateleft(int[] arr,int d) {
		d=d%arr.length;
		int[] temp=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			temp[i]= arr[(i+d)% arr.length];

		}
		System.arraycopy(temp,0,arr,0,arr.length);	
	}
	
	//Runner code that is the main progress to use these functions
	 public static void main(String[] args) {
	        int[] array = {1, 2, 3, 4, 5};

	        System.out.print("Original array:\n");
	        printArray(array);

	        reverseArray(array);
	        System.out.print("Reversed array: ");
	        printArray(array);

	        rotateleft(array, 2);
	        System.out.print("Array after rotating left by 2: ");
	        printArray(array);
	 }

}
