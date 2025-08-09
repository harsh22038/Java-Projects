package com.javaoopconceptsdemo;

public class Manager extends Employee {
	//Demonstrate Multilevel Inheritance 
	      //Manager is the parameterized Constructor
	           public Manager(String name,int age,String department) {
	        	   super(name,age,department);
		
	}
	
	public void manage() {
		System.out.println("Managing the team efficiently.");
	}
	

}
