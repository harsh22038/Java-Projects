package com.javaexceptionhandling;
import java.util.Scanner;

public class ExceptionHandlingExamples {
	public void demonstrateTryCatchFinally() {
		Scanner scanner=new Scanner(System.in);
		try {
			System.out.print("Enter Numerator:");
			int a= scanner.nextInt();
			System.out.print("Enter Denominator:");
			int b= scanner.nextInt();
			int result = a/b;
			System.out.println("Result: "+result);
			}
		catch(ArithmeticException ex) {
			System.out.println("Error: Cannot divide bt Zero...");
            }
		catch(Exception ex) {
			System.out.println("Unknown error occured: "+ex.getMessage());
            }
		finally {
			System.out.println("This block always executes...");
			}
		scanner.close();
	    }
	    
	 public void demonstrateMultipleExceptions() {
		 try {
			 int[] numbers = new int[5];
			 numbers[5] = 10; //ArrayIndexOutOfBoundException		 
		 }
		 catch(ArrayIndexOutOfBoundsException ex) {
			 System.out.println("General Exception: "+ex.getMessage());
		 } 
       }
	 public void demonstrateCustomException()
	 {
		 DivisionService service = new DivisionService();
		 try {
			 System.out.println("Safe division result: "+service.safeDivide(10,0));
		 }
		 catch(CustomException e) {
			 System.out.println("Custom Exception caught: " +e.getMessage());
		 }
	 }

}
