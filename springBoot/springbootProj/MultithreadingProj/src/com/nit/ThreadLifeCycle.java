package com.nit;

public class ThreadLifeCycle extends Thread {
	@Override
	public void run() {
		System.out.println("new Thread Start");
		System.out.println(getState()); //runnable
		System.out.println("I am in run method ");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("new Thread Ends");
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ThreadLifeCycle tlc=new ThreadLifeCycle();
	     System.out.println(tlc.getState()); //new 
		 tlc.start();
		 System.out.println(tlc.getState());// Runnable
		 Thread.sleep(1000);
		 System.out.println(tlc.getState()); //time_waiting
		 Thread.sleep(3000);
		 
		 System.out.println(tlc.getState()); //TERMINATED
		 
		 tlc.start();
	}

}
