package com.javaiteratorsandfrequencymaps;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Here we will call Top-k and Bottom-k Methods
		System.out.println("=== Iterator Demo ===");
		IteratorDemo iteratorDemo = new IteratorDemo();
		iteratorDemo.demonstrateIterator();
		System.out.println("\n=== Frequency Map Demo ===");
		FrequencyMapsDemo frequencyMapsDemo = new FrequencyMapsDemo();
		String sampleText = "Java is powerful.Java is robust.Java is fast.But Python is used in machine learning";
		frequencyMapsDemo.countWordFrequency(sampleText);
		frequencyMapsDemo.printTopKFrequentWords(sampleText,3);
	    frequencyMapsDemo.printBottomKFrequentWords(sampleText,3);
		
		
		

	}

}
