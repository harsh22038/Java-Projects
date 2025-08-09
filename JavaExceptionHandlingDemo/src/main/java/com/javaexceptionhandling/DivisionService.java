package com.javaexceptionhandling;

public class DivisionService {
	public int didvide(int a,int b) throws ArithmeticException{
		return a/b; //Can throw Arithmetic Exception
	}
	public int safeDivide(int a, int b) throws CustomException{
		if(b==0) {
			throw new CustomException("Division by Zero is not allowed");
		}
		return a/b;
	}

}
