package com.nit;



class A extends Thread{
	B b;

	public void setA(B b) {
		this.b = b;
	}
	
	@Override
	public void run() {
		System.out.println("Class A Started");
		try {
			b.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Class A Resume");
		System.out.println("B Termmination");
	}
	
}
class B extends Thread{
	A a;

	public void setA(A a) {
		this.a = a;
	}
	@Override
	public void run() {
		System.out.println("Class B Started");
		try {
			join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Class B Resume");
		System.out.println("Termmination");
	}
}

public class DeadLockDemo {
	public static void main(String[] args) {
		A a=new A();
		B b=new B();
		a.setA(b);
		b.setA(a);
		a.start();
		b.start();
	}

}
