package com.accessmodifier;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1.Interface Demonstration...
		Payment creditPayment=new CreditCardPayment();
		creditPayment.pay(150.75);
		
		Payment upiPayment=new UpiPayment();
		upiPayment.pay(90.50);
		
		//2.Access Modifiers Demo..
		AccessModifierDemo demo=new AccessModifierDemo();
		demo.demonstrateAccess();
		
		//3.Package Usage Demo
		PackageUsageDemo packageDemo=new PackageUsageDemo();
		packageDemo.showPackageUsage();
		
		

	}

}
