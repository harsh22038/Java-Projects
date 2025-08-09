package com.javaoopconceptsdemo;

public interface BirdsInterfaceDemo {
	public void Bird();
	public void fly();
}

class Dove implements BirdsInterfaceDemo{
	public void Bird() {
		System.out.println("Dove is a bird");
	}
	public void fly() {
		System.out.println("Dove is a flying bird");
		
	}	
}


class Ostrich implements BirdsInterfaceDemo{
	public void Bird() {
		System.out.println("Ostrich is the largest bird");
	}
	public void fly() {
		System.out.println("Orstrich is flight less bird");
		
	}
}


