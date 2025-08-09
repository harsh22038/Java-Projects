package com.accessmodifier;

public class UpiPayment implements Payment{
	public void pay(double amount) {
		System.out.println("Paid " +amount+ " using UPI");
	}

}
