package com.zen;

class A2 extends Thread {
	B2 b;

	public void setB(B2 b) {
		this.b = b;
	}

	public synchronized void m1(B2 b) {
		System.out.println("A2 M1 start...");
		
		try {
			sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		b.m4();
		System.out.println("A2 M1 resume...");
		System.out.println("A2 M1 Ends...");

	}

	public synchronized void m3() {
		System.out.println("A2 M3 start...");
		System.out.println("A2 M3 Ends...");
	}
	
	@Override
	public void run() {
		System.out.println("Thread1 start :");
		m1(b);
		System.out.println("Thread1 Ends :");
	}
	
}

class B2 extends Thread {
	A2 a;

	public void setA(A2 a) {
		this.a = a;
	}

	public synchronized void m2(A2 a) {
		System.out.println("B2 M2 start...");
		try {
			sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		a.m3();
		System.out.println("B2 M2 resume...");
		System.out.println("B2 M2 Ends...");
	}

	public synchronized void m4() {
		System.out.println("B2 M4 start...");
		System.out.println("B2 M4 Ends...");
	}
	@Override
	public void run() {
		System.out.println("Thread2 start :");
		m2(a);
		System.out.println("Thread2 Ends :");
	}
	

}

public class DeadLockBySyncronization {
	public static void main(String[] args) {
		A2 a=new A2();
		B2 b=new B2();
		a.setB(b);
		b.setA(a);
		a.start();
		b.start();
	}


}
