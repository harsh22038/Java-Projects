package com.javacollectionframeworks;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
	//This program demonstrates use of HashSet and TreeSet
	public void showSetUsage() {
		Set<Integer> hashSet= new HashSet<>();
		hashSet.add(10);
		hashSet.add(20);
		hashSet.add(10); //Duplicate..
		
		System.out.println("HashSet(no duplicate,unordered):"+hashSet);
		
		Set<Integer> treeSet= new TreeSet<>();
		treeSet.add(30);
		treeSet.add(25);
		treeSet.add(15);
	}

}
