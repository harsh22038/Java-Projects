package com.javabasics.conditions;

public class ConditionsDemo {
	public static void main(String[] args) {
		//TODO Auto-generated method stub 
		int number=15;
		if(number%2==0){
			System.out.println(number+"is even");
		}
		else {
			System.out.println(number+"is odd");
		}
		switch(number%3) {
		case 0:
			System.out.println(number+"is divisible by 3");
		break;
		case 1:
			System.out.println(number+"gives reminder 1 when divisible by 3");
		break;
		case 2:
			System.out.println(number+"gives reminder 2 when divisiuble by 3");
		break;
		
		}
	}

}
