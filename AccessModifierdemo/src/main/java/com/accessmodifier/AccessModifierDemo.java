package com.accessmodifier;

public class AccessModifierDemo {
	public String publicVar="Public Variable";
	protected String protectedVar="Protected Variable";
	String defaultVar="Default(Package-private) variable";
	private String privateVar="Private variable";
	
	public void publicMethod() {
		System.out.println("Public Method Accessed");
	}
	protected void protectedMethod() {
		System.out.println("Protected Method Accessed");
	}
	void defaultMethod() {
		System.out.println("Protected Method Accessed");
	}
	private void privateMethod() {
		System.out.println("Private Method Accesssed");
	}
	public void demonstrateAccess() {
		System.out.println(publicVar);
		System.out.println(protectedVar);
		System.out.println(defaultVar);
		System.out.println(privateVar);
		publicMethod();
		protectedMethod();
		
		
	}

}
