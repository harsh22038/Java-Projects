package com.javastringoperations;

public class StringMethods {
	public static void main(String[] args ) {
		String str=" Hello EveryOne To JAVA Interview!";
		System.out.println("Trim:" +str.trim());
		System.out.println("To Upper:"+str.toUpperCase()+ "'");
		System.out.println("Contains 'View': " +str.contains("view"));
		System.out.println("Replace 'a' with '@': "+str.replace('a', '@'));
		System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
		
	}

}
