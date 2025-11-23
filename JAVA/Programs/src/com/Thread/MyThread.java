package com.Thread;

public class MyThread extends Thread {
	public void run() {
		for (int i = 1; i <= 5; i++) {
        System.out.println(getName() + " (Priority: " + getPriority() + ") - Count: " + i);
        try {
            Thread.sleep(100); // sleep for 100ms
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
	


public static void main (String[]args) {
	MyThread t1= new MyThread();
	MyThread t2= new MyThread();
	MyThread t3= new MyThread();
	
	t1.setPriority(MAX_PRIORITY);
	t2.setPriority(MIN_PRIORITY);
	t3.setPriority(NORM_PRIORITY);
	
	t1.start();
	t2.start();
	t3.start();
	
}
}
