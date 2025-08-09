package com.javamultithreading;

public class MyThread extends Thread{
	private final String name;
	public MyThread(String name) {
		this.name = name;
	}
	@Override
	public void run() {
		for(int i =1; i<=5; i++) {
			System.out.println(name+ "Count: " +i);
		}
		try {
			Thread.sleep(500);
		}
		catch(InterruptedException e) {
			System.out.println(name+"Interruped...");
		}
	}
	
}


