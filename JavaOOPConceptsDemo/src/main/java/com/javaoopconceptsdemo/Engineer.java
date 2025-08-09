package com.javaoopconceptsdemo;

public class Engineer extends Employee {
	//Demonstrate the Method overloading
	      //Create a parameterized Constructor
	            public Engineer(String name,int age,String department) {
	            	super(name,age,department);
	            }
	      //Method Overloading
	            public void work(String project) {
	            	System.out.println("Working on project:"+project);
	            	
	            }
	

}
