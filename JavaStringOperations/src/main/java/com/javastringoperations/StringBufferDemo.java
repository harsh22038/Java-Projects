package com.javastringoperations;

public class StringBufferDemo {
	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Thread safe");
		sb.append(" ");
		sb.append("Buffer");
		sb.reverse();
		System.out.println("Reversed: "+sb.toString());
	}

}
