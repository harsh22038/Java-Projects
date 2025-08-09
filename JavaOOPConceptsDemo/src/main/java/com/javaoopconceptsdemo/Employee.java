package com.javaoopconceptsdemo;

public class Employee extends Person {
	//Demostrating Inheritence and Method Overriding
	      String department;
	   
	//Parametarized Constructor Employee 
	      public Employee(String name,int age,String department) {
	    	  super(name,age);
	    	  this.department=department;
	      }
		   
    //Method overrding
	     @Override
	     public void introduce() {
	    	 super.introduce();
	    	 System.out.println("I work in the "+department+"department");
	    	  }
		  
	   }
	
	
	


