package com.javabasics.datatypes;
import java.util.ArrayList;

public class NonPrimitiveDatatypesDemo {
	public static void main(String[] args) {
		//string
		String name="John";
		
		//Array
		int[] numbers= {1,2,3,4,5,6};
		
		//object class
		Student Student=new Student("John",21);
		
		//ArrayList
		ArrayList<String> fruits=new ArrayList<>();
		fruits.add("Apple");
		fruits.add("banana");
		fruits.add("Mango");
		fruits.add("Avacado");
		fruits.add("Papaya");
		
		System.out.println("----Non Primitive Datatypes-------");
		System.out.println("String:"+name);
		System.out.println("Array:");
		for(int n:numbers) {
			System.out.println(n+" ");
		}
		System.out.println();
		System.out.println("custom object:" +Student);
		System.out.println("ArrayList:" +fruits);
		
	}

}
