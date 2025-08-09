package com.javacollectionframeworks;

public class DecisionMakingDemo {
	//Here I demonstrate decision making demo if-else,while,ternery..
	public void showDecisionMaking(int number) {
		//If-else
		if(number>0) {
			System.out.println("Positive Nmuber");
		}
		else if(number<0) {
			System.out.println("Negative Number");
		}
		else {
			System.out.println("Zero");
		}
		
		//Switch case
		switch(number) {
		case 1:
			System.out.println("One");
			break;
		case 2:
			System.out.println("Two");
			break;
		default:
			System.out.println("Not One or Two");
		}
		
		//ternery Operator
		String result = (number%2 ==0)?"Even":"Odd";
		System.out.println("Ternery Check: "+result);
		
	
	}
	

}
