package com.javabasics;
import com.javabasics.operators.OperatorsDemo;
import com.javabasics.datatypes.DatatypesMain;
import com.javabasics.loops.LoopsDemo;
import com.javabasics.conditions.ConditionsDemo;
import com.javabasics.variables.VariableDemo;

public class Main{
	public static void main(String[] args) {
		System.out.println("Java Basics Demonstration ");
		System.out.println("\n----Data Types---");
		DatatypesMain.main(args);
		System.out.println("\n----Variables----");
		VariableDemo.main(args);
		System.out.println("\n----operators----");
		OperatorsDemo.main(args);
		System.out.println("\n----Conditions----");
		ConditionsDemo.main(args);
		System.out.println("\n----Loops----");
		LoopsDemo.main(args);
		
	}
}
	
  
