package com.zen;

public class Threadindependently {
	public static void main(String[] args) {
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		t1.run();
		t1.start();
		t2.start();
	}

}

class Thread1 extends Thread {
	@SuppressWarnings("null")
	static void m1() {
		String s1=null;
		s1.toUpperCase();
		System.out.println("Thread1.m1()");
	}
	@Override
	public void run() {
		System.out.println("Thread0 Run start");
		m1();
		System.out.println("Thread0 Run Ends");
	}
}
class Thread2 extends Thread {
	static void m1() {
		System.out.println("Thread2.m1()");
	}
	@Override
	public void run() {
		System.out.println("Thread1 Run start");
		m1();
		System.out.println("Thread1 Run Ends");
	}
}
