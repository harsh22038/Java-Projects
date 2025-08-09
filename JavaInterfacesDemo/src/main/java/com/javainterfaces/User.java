package com.javainterfaces;

public class User {
	//Demonstration of getter and setter in interfaces
	private String name;
	private int age;
	private String email;
	
    public User() {}
    	//This is the body of the parameterized constr.
    	public User(String name, int age, String email) {
        this.name=name;
        this.age=age;
        this.email=email;
    }
    	//Getters and setters
    	public String getName() {
    		return name;
    	}
    	public void setName(String name) {
    		this.name=name;
    	}
    	
    	public int getAge() {
    		return age;
    	}
    	public void setAge(int age) {
    		this.age=age;
    	}
    	public String getEmail() {
    		return email;
    	}
        
    	public void setEmail(String email) {
    		this.email=email;
    	}
    	//To string for displaying the data
    	@Override
    	public String toString() {
    		return "User{name='"+name+"',age="+age+",email='"+email+"'}";
    	}
}
