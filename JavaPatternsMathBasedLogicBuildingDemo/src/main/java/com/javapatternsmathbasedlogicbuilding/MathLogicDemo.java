package com.javapatternsmathbasedlogicbuilding;
import java.util.Scanner;

public class MathLogicDemo {
	
	//DigitSum
	public int sumOfDigits(int num)
	{
		int sum=0;
		while(num!=0)
		{
			sum+=num%10;
			num=num/10;
		}
		return sum;
	}
	
	//Reverse of a number
	public int  reverseNumber(int number) {
		 int reversed = 0;
		 while(number!=0) {
			 reversed = reversed * 10 + number%10;
			 number/=10;
			 
		 }
		 return reversed;
	 }
	
	//To check PrimeNmber or not
	public boolean isPrime(int n) 
	{
		if(n<=1)
			return false;
		for (int i=2;i*i<=n;i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
	
	//To check nth Prime
	public int nthPrime(int n)
	{
		int count=0,num=2;
		while(true)
		{
			if(isPrime(num))
			{
				count++;
				if(count==n)
					return num;
			}
			num++;
		}
	}
	
}