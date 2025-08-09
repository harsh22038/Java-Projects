package com.javastringoperations;

public class StringBasics {
	public static void main(String[] args) {
		String str="Hello"; //Declaration ands definition
		String str2="World";
		String str3= str+" " +str2;
		System.out.println("concatenation:"+str3);
		System.out.println("Substring:" +str3.substring(0,5));
		System.out.println("Equals:"+str.equals("Hello"));
		System.out.println("Compare to: "+str.compareTo("Hello"));
	}
}
