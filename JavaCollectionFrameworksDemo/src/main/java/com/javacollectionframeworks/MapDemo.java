package com.javacollectionframeworks;
import java.util.HashMap;
import java.util.Map;

public class MapDemo {
	//Here I demonstrate how to use Map
	public void showMapUsage() {
		Map<Integer,String> studentMap = new HashMap<>();
		studentMap.put(101,"Alice");
		studentMap.put(102,"Bob");
		studentMap.put(103,"Charlie");
		
		System.out.println("Student Map: ");
		for(Map.Entry<Integer,String>entry:studentMap.entrySet()) {
			System.out.println("Roll"+entry.getKey()+",Name: "+entry.getValue());
			
		}
	}

}
