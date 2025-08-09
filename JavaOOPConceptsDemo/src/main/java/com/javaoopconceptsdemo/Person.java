package com.javaoopconceptsdemo;

public class Person {
	//Demonstrating Class,object and Constructor in Person.java class
	String name;
	int age;
	//Constructor
	public Person(String name,int age) {
		this.name=name;
		this.age=age;
	}
	//Method
	public void introduce() {
		System.out.println("Hi,I am " +name+",Age:"+age);
	}

}
