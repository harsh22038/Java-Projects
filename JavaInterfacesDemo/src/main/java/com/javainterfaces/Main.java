package com.javainterfaces;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	   Scanner scanner=new Scanner(System.in);
	   UserManager userManager=new UserManager();
	   System.out.println("Java interface and OOP demo");
	   System.out.println("Enter number of users to inout");
	   int count=Integer.parseInt(scanner.nextLine());
	   
	   for(int i=0;i<count;i++) {
		   System.out.println("Name: ");
		   String name=scanner.nextLine();
		   
		   System.out.println("Age: ");
		   int age=Integer.parseInt(scanner.nextLine());
		   
		   System.out.println("Email: ");
		   String email=scanner.nextLine();
		   
		   User user=new User();
		   user.setName(name);
		   user.setAge(age);
		   user.setEmail(email);
		   
		   userManager.addUser(user);
	   }
	   
	   System.out.println("\n Displaying all Users");
	   userManager.displayUser();
	   scanner.close();
	   

	}

}
