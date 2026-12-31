package com.zen;

class A1 extends Thread{
	B1 b;
	public void setB(B1 b) {
		this.b = b;
	}
	@Override
	public void run() {
		System.out.println("A1 start");
		try {
			b.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("A1 Resume");
		System.out.println("A1 Ends");
	}
}
class B1 extends Thread{
	A1 a;
	
	public void setA(A1 a) {
		this.a = a;
	}

	@Override
	public void run() {
		System.out.println("B1 start");
//		try {
//			a.join();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		System.out.println("B1 Resume");
		System.out.println("B1 Ends");
	}
}
public class DeadLockByJoin {
	public static void main(String[] args) {
		A1 a=new A1();
		B1 b=new B1();
		a.setB(b);
		b.setA(a);
		a.start();
		b.start();
	}

}
