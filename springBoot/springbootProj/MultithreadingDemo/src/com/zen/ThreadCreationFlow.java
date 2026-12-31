package com.zen;

public class ThreadCreationFlow extends Thread {
	
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread-0 --> "+i);
		}
		System.out.println(Thread.currentThread().getName());
	}
	public static void main(String[] args) {
		System.out.println("Main Thread Start ....");
		ThreadCreationFlow tc=new ThreadCreationFlow();
		tc.start();
		for(int i=0;i<10;i++) {
			System.out.println("MAIN :--> "+i);
		}
		
		System.out.println("Main Thread End");
	}

}



// start method tell jvm you create new Thread

// after creating new Thread JVm Call Run Method