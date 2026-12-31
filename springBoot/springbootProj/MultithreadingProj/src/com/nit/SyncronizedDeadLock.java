package com.nit;

class C extends Thread {
	D d;
	
     public void setD(D d) {
		this.d = d;
	}

	 @Override
    public void run() {	
    	// TODO Auto-generated method stub
    	m1(d);
    }
	
	synchronized void m1(D d) {
		System.out.println("C class M1 Start");
		d.m4();
		System.out.println("C class M1 Ends");

	}

	synchronized void m3() {
		System.out.println("C class M3 Start");
		System.out.println("C class M3 Ends");
	}
}

class D extends Thread {
	C c;
	
	 public void setC(C c) {
		this.c = c;
	}
	 @Override
	    public void run() {
		 m2(c);

	    }
	synchronized void m2(C c) {
		System.out.println("D class M2 Start");
		c.m3();
		System.out.println("D class M2 Ends");
	}

	synchronized void m4() {
		System.out.println("D class M4 Start");
		System.out.println("D class M4 Ends");
	}

}

public class SyncronizedDeadLock {
	public static void main(String[] args) {
		C c=new C();
		D d=new D();
		c.setD(d);
		d.setC(c);
		c.start();
		d.start();
	}
}
