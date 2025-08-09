package com.accessmodifier;

//This is my interface implementation
public class CreditCardPayment implements Payment {
	@Override
	public void pay(double amount) {
		System.out.println("Paid " +amount+" using Credit card");
	}
	
	

}
