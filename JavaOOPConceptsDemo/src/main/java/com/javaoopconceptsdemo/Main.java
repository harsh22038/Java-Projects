package com.javaoopconceptsdemo;

public class Main {
	public static void main(String[] args) {
		Person person= new Person("Alice",30);
		person.introduce();
		
		Employee employee=new Employee("Bob",25,"IT ");
		employee.introduce();
		
		Manager manager=new Manager("Charlie",40,"HR ");
		manager.introduce();
		manager.manage();
		
		Engineer engineer=new Engineer("David",28,"Development ");
		engineer.introduce();
		//engineer.work();
		engineer.work("AI system");
		
		Shape circle=new Circle(5);
		System.out.println("Area of Circle: "+circle.area());
		
		Shape square=new Square(4);
		System.out.println("Area of Square: "+square.area());
		
		FinalDemo finalDemo=new FinalDemo();
		finalDemo.show();
		
		
		
	}

}
