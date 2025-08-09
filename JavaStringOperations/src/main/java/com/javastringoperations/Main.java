package com.javastringoperations;
import com.javastringoperations.StringBasics;
import com.javastringoperations.StringMethods;
import com.javastringoperations.StringBuilderDemo;
import com.javastringoperations.StringBufferDemo;

public class Main {
	public static void main(String[] args) {
		System.out.println("-----Java String Operations-----");
		
		System.out.println("----String Basics----");
		StringBasics.main(args);
		
		System.out.println("----String Methods----");
		StringMethods.main(args);
		
		System.out.println("----String Builder----");
		StringBuilderDemo.main(args);
		
		System.out.println("----String Buffer----");
		StringBufferDemo.main(args);
	}

}
