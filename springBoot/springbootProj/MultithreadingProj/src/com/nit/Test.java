package com.nit;

class MyThread implements Runnable{

	@Override
	public void run() {
		System.out.print("Hello ");
	}
	
}
class MyThread1 implements Runnable{
	
	@Override
	public void run() {
		System.out.println(" Hello ");
	}
	
}


public class Test {
	public static void main(String[] args) {
		 MyThread myThread=new MyThread();
		 MyThread1 myThread1=new MyThread1();
		 Thread th=new Thread(myThread);
		 Thread th1=new Thread(myThread1);
		 th.start();
		 IO.println(th.getName());
		 th1.start();
		 IO.println(th1.getName());
		System.out.println("Hi");
	}

}
