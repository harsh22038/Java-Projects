package com.javamultithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("==Thread by Extending Thread==");
		MyThread t1 = new MyThread("Thread-one");
		MyThread t2 = new MyThread("Thread-two");
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		}
		catch(InterruptedException e) {
			System.out.println("Main Thread Interrupted...");
		}
		System.out.println("===Thread by Implementing runnable==");
		Thread r1=new Thread(new MyRunnable("RunnableTask"));
		r1.start();
		try {
			r1.join();
		}
		catch(InterruptedException e) {
			System.out.println("Main Thread Interrpted...");
		}
		System.out.println("\n===ExecutorService Example==");
		new ExecutorServiceDemo().runExecutorExample();
		System.out.println("\n ===Synchronized Counter demo ====");
		new SyncDemo().runSyncExample();
   
	}

}
