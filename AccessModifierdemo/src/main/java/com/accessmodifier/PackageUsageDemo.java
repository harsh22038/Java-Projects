package com.accessmodifier;
import java.util.Date;
import java.util.ArrayList;

public class PackageUsageDemo {
	//this class uses in-built java packages...
	public void showPackageUsage() {
		Date currentDate=new Date();
		System.out.println("Current Date: "+currentDate);
		
		ArrayList<String> list=new ArrayList<>();
		list.add("Java");
		list.add("Interface");
		list.add("Demo");
		
		System.out.println("ArrayList Contents:");
		for(String item:list) {
			System.out.println(item);
		}
	}
}

