package com.javastringoperations;
import java.util.Scanner;

public class StringArrayOperations {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String[] name=new String[2];
		String[] email=new String[2];
		
		for(int i=0;i<2;i++) {
			System.out.println("Enter the details of Employee" +(i+1)+":");
			
			System.out.print("Name: ");
			name[i]=sc.nextLine();
			
			System.out.print("Email Id: ");
			email[i]=sc.nextLine();
		}
		
		//Display Employee details
		for(int i=0;i<2;i++) {
			System.out.println("Employee" +(i+1)+" ");
			System.out.println("Name:"+name[i]);
			System.out.println("Email Id:"+email[i]);
		}
		
		
	}

}
