package com.javabasics.datatypes;
import java.util.List;
import java.util.Arrays;
public class DerivedDatatypesDemo {
	enum Day{Monday,Tuesday,Wednesday}
	interface Greetable{
		void greet();
		}
	static class Greeter implements Greetable{
		public void greet() {
			System.out.println("Hello from Greeter!!");
			}
	 }
	public static void main(String[] args) {
		//Display the Array
		String[] names= {"Alice","Bob"};
		//Display the Enum
		Day today=Day.Monday;
		
		//Display interface and class
		Greetable greeter=new Greeter();
		
		//Collection
		List<Integer> list=Arrays.asList(10,20,30);
		System.out.println("-----Derived Datatypes------");
		System.out.println("Array:"+Arrays.toString(names));
		System.out.println("Enum:"+today);
		greeter.greet();
		System.out.println("List:"+list);
		}
  }

