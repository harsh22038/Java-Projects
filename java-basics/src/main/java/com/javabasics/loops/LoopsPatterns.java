package com.javabasics.loops;

public class LoopsPatterns {
	
	public static void pattern1(String[] args) {
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	public static void pattern2(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	public static void pattern3(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5-i+1;j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}
	}
	
	public static void pattern4(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" " );
			}
			System.out.println("");
		}
	}
	
	public static void pattern5(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" " );
			}
			System.out.println("");
		}
	}
	
	public static void pattern6(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5-i+1;j++) {
				System.out.print(j+" " );
			}
			System.out.println("");
		}
	}
	
	public static void pattern7(String[] args) {
		for(int i=0;i<=4;i++) {
			//space
			for(int j=1;j<=5-i-1;j++) {
				System.out.print(" ");
			}
			//star
			for(int j=1;j<=2*i+1;j++) {
				System.out.print("*");
			}
			//space
			for(int j=1;j<=5-i-1;j++) {
				System.out.print(" ");
			}
			System.out.println("");
		}
	}
	//Main function
	public static void main(String[] args) {
		//Print pattern1
		System.out.println("---Pattern 1---");
		pattern1(args);
		System.out.println("");
		
		//Print pattern2
		System.out.println("---Pattern 2---");
		pattern2(args);
		System.out.println("");
		
		//Print pattern3
		System.out.println("---Pattern 3---");
		pattern3(args);
		System.out.println("");
		
		//Print Pattern4
		System.out.println("---Pattern 4---");
		pattern4(args);
		System.out.println("");
		
		//Print Pattern5
		System.out.println("---Pattern 5---");
		pattern5(args);
		System.out.println("");
		
		//Print Pattern6
		System.out.println("---Pattern 6---");
		pattern6(args);
		System.out.println("");
		
		//Print Pattern7
		System.out.println("---Pattern 7---");
		pattern7 (args);
		System.out.println("");
	}

}
