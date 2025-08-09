package com.javamultithreading;

public class MyRunnable implements Runnable{
	private final String taskName;
	public MyRunnable(String taskName) {
		this.taskName=taskName;
	}
	@Override
	public void run() {
		for(int i=1; i<=3;i++) {
			System.out.println(taskName+"is running step"+i);
			try {
				Thread.sleep(300);
			}
			catch(InterruptedException e) {
				System.out.println(taskName+"interrupted...");
			}
		}
	}

}
