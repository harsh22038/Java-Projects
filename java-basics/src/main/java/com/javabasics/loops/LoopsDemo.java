package com.javabasics.loops;

public class LoopsDemo {
	public static void main(String[] args){
		//for loop
		for(int i=1; i<=5;i++)
		{
			System.out.println("For loop iteration:" +i);
		}
		
		//While loop
		int j=1;
		{
			System.out.println("While loop iteration:" +j);
			j++;
		}
		
		//do-while loop
		int k=1;
		do {
			System.out.println("Do-While loop iteration:" +k);
			k++;
		}while(k<=5);
	}
	

}
