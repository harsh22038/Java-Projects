package com.javaoopconceptsdemo;

public class FinalDemo {
		//How to use final class and final method
		//If a class is made final then we cannot create a child class or subclass of it.
		//If we place a final before a method then it cannot be overridden.
	public final void show()
	{
		System.out.println("This is a final class in a final method.");
	}

}
