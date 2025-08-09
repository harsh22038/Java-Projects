package com.javaoopconceptsdemo;

public class Circle extends Shape {
	 private double radius;
	 //Create a parameterized constructor circle
	  public Circle(double radius) {
		  this.radius=radius;
	  }
	  @Override
	  public double area() {
		  return Math.PI*radius*radius;
	  }

}
