package com.javaiteratorsandfrequencymaps;
import java.util.*;

public class FrequencyMapsDemo {
	public void countWordFrequency(String text) {
		String[] words = text.toLowerCase().split("\\W+");
		Map<String,Integer> frequencyMap = new HashMap<>();
		
		for(String word:words) {
			frequencyMap.put(word,frequencyMap.getOrDefault(word,0)+1);
		}
		
		System.out.println("Word Frequency Map: ");
		
		for(Map.Entry<String,Integer> entry:frequencyMap.entrySet()) {
			System.out.println(entry.getKey()+"->"+entry.getValue());
		}
	}
	
	public void printTopKFrequentWords(String text, int k) {
        String[] words = text.toLowerCase().split("\\W+");
        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String word : words) {
            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        }

        PriorityQueue<Map.Entry<String, Integer>> maxHeap =
        		new PriorityQueue<>((a,b)->b.getValue()- a.getValue());
                maxHeap.addAll(frequencyMap.entrySet());
        System.out.println("\nTop" +k+ "Frequent Words:");
        for(int i=0;i<k && !maxHeap.isEmpty(); i++) {
        	Map.Entry<String, Integer> entry = maxHeap.poll();
        	System.out.println(entry.getKey()+ "->" +entry.getValue());
        }
     }
	 
	public void printBottomKFrequentWords(String text,int k) {
		String[] words = text.toLowerCase().split("\\W+");
		Map<String, Integer> frequencyMap = new HashMap<>();
        
        for(String word:words) {
        	frequencyMap.put(word,frequencyMap.getOrDefault(word, 0)+1);
        }
        
      PriorityQueue<Map.Entry<String,Integer>> minHeap = new PriorityQueue<>(Map.Entry.comparingByValue());
      minHeap.addAll(frequencyMap.entrySet());
      
      System.out.println("\nBottom"+k+ "Frequent Words:");
      for(int i = 0;i<k &&! minHeap.isEmpty();i++) {
    	  Map.Entry<String,Integer> entry = minHeap.poll();
    	  System.out.println(entry.getKey()+"->"+entry.getValue());
       }
	}
}
