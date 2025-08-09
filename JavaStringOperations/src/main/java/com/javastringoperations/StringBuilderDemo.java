package com.javastringoperations;

public class StringBuilderDemo {
	public static void main(String[] args) {
		StringBuilder sb= new StringBuilder("JAVA");
		sb.append(" programming");
		sb.insert(0,"Welcome to ");
		sb.replace(11,15,"JAVA");
		System.out.println("RESULT: "+sb.toString());
	}

}
