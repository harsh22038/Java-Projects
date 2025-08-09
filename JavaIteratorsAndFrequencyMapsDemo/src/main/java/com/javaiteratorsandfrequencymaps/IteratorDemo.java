package com.javaiteratorsandfrequencymaps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {
	public void demonstrateIterator() {
		List<String> languages = new ArrayList<>();
		languages.add("Java");
		languages.add("Python");
		languages.add("C++");
		languages.add("Go");
		
		System.out.println("Iterating using Iterator:");
		Iterator<String> iterator = languages.iterator();
		while(iterator.hasNext()) {
			String lang = iterator.next();
			System.out.println("Language: " +lang);
		}
		System.out.println("\n Removing elements while iterating: ");
		iterator = languages.iterator();
		while(iterator.hasNext()){
			String lang = iterator.next();
			if(lang.equals("C++")){
			   iterator.remove();
			}
			System.out.println("After Removal: "+languages);
		}
	}
}

