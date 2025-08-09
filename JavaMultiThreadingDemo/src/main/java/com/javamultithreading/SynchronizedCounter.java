package com.javamultithreading;

public class SynchronizedCounter {
	//here we are demonstrating shared resource with synchronization...
	private int count = 0;
	public synchronized void increment() {
		System.out.println("Count:"+count);
	}
	public int getcount() {
		return count;
	}

}
