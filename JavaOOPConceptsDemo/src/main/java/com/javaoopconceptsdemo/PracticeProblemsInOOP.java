package com.javaoopconceptsdemo;

public class PracticeProblemsInOOP {
	//Main class to demonstrate the functionality
	 public static void main(String[] args) {
	     // Create instances of each bird type
	     Birds Bird = new Birds();
	     Pigeon pigeon = new Pigeon();
	     Kite kite = new Kite();
	     Kiwi kiwi = new Kiwi();
	     
	     //method overriding
	     System.out.println("--- Bird ---"); 
	     Bird.describe();
	     Bird.fly();
	     
	     System.out.println("\n--- Pigeon ---");
	     pigeon.describe();
	     pigeon.fly();
	     
	     System.out.println("\n--- Kite ---");
	     kite.describe();
	     kite.fly();
	     
	     System.out.println("\n--- Kiwi ---");
	     kiwi.describe();
	     kiwi.fly();
	     
	     System.out.println("\n--- Ostrich ---");
	     Ostrich ostrich=new Ostrich();
	     ostrich.Bird();
	     ostrich.fly();
	   
	}

}
