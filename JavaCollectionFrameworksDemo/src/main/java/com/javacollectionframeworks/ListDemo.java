package com.javacollectionframeworks;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListDemo {
	//This program demonstrates arraylist and linkedlist...
	public void showListUsage() {
		List<String> arrayList = new ArrayList<>();
		arrayList.add("Java");
		arrayList.add("Python");
		arrayList.add("C++");
		
		System.out.println("ArrayList"+arrayList);
		
		List<String> linkedList = new LinkedList<>();
		linkedList.add("String");
		linkedList.add("Hibernate");
		
		System.out.println("LinkedList: "+linkedList);
		
	}

}
