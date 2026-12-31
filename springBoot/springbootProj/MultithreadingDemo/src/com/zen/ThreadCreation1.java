package com.zen;

public class ThreadCreation1 extends Thread {
	
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.print(i);
		}
		System.out.println(Thread.currentThread().getName());
	}
	
	public static void main(String[] args) {
		System.out.println("Main Thread Start ....");
		ThreadCreation1 tc=new ThreadCreation1();
		tc.start();
		System.out.println("Main Thread End");
	}

}



// start method tell jvm you create new Thread

// after creating new Thread JVm Call Run Method