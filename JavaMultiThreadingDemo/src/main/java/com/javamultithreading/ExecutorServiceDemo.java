package com.javamultithreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceDemo {
	//This program demonstrates concurrency issue and use of executor service
	public void runExecutorExample(){
		//Here executer creates fixed Thread pool of size 2
		ExecutorService executor = Executors.newFixedThreadPool(2);
		//here executor object calls 
		executor.submit(new MyRunnable("Task-1"));
		executor.submit(new MyRunnable("Task-2"));
		executor.submit(new MyRunnable("Task-3"));
		executor.shutdown();
		
		
	}
	

}
