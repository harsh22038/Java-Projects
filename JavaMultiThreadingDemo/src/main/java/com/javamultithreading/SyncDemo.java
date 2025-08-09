package com.javamultithreading;

public class SyncDemo {
	public void runSyncExample() {
		SynchronizedCounter counter = new SynchronizedCounter();
		Runnable task=() ->{
			for(int i=0;i<5;i++) {
				counter.increment();
				try {
					Thread.sleep(200);
			}
				catch(InterruptedException e) {
					System.out.println("Thread interrupted...");
				}
		}			
		}; //This is the closing bracket of runnable..so you must close it by semicolon(;)
           Thread t1 = new Thread(task,"Thread-A");
           Thread t2 = new Thread(task,"Thread-B");
           t1.start();
           t2.start();
  
	  }
	}

