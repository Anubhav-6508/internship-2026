package com.nit;

public class SyncroDemo extends Thread{
	int a;
	int b;
	@Override
	public void run() {
		System.out.println(
	            Thread.currentThread().getName()
	        );

		
		IO.println(add(1, 2));
	}
	
  public synchronized int add(int x,int y) {
		this.a=x; // 100
		this.b=y;  //200
		 System.out.println(
		            Thread.currentThread().getName()
		            + " : a = " + a + ", b = " + b
		        );

		        try {
		            Thread.sleep(100);
		        } catch (InterruptedException e) {
		            e.printStackTrace();
		        }

		        return a + b; //30  //300
	}
	public static void main(String[] args) {
		SyncroDemo sd=new SyncroDemo();
		
		  Thread t1 = new Thread(() -> {
	            System.out.println("Result 1: " + sd.add(10, 20));
	        }, "Thread-1");

	        Thread t2 = new Thread(() -> {
	            System.out.println("Result 2: " + sd.add(100, 200));
	        }, "Thread-2");

		t1.start();
		t2.start();
	}

}

