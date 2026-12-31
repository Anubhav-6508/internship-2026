package com.nit;




public class ThreadSchedulling {
	
	public static void main(String[] args) throws InterruptedException {
		System.out.println("main start");
			MyThread2 m2=new MyThread2();
			m2.start();
			Thread.yield();
			Thread.sleep(1000);
			m2.interrupt();
		System.out.println("main End");
	}

}
class MyThread2 extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("MyThread.run()");
		/*
		 * try { Thread.sleep(5000); } catch (InterruptedException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 */
		System.out.println("MyThread2 resume");
		System.out.println("MyThread2 Ends..");
		
	}
}
