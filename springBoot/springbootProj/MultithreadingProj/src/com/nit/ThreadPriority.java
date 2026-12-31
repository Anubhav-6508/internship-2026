package com.nit;

class Demo extends Thread{
	@Override
	public void run() {
		for(int i=1;i<10;i++) {
			System.out.println(getName()+" "+i);
		}
	}
}
public class ThreadPriority {
	public static void main(String[] args) {
		Thread thread = Thread.currentThread();
		System.out.println("main "+ thread.getName() +thread.getId() +" " + thread.threadId());
		Demo d1=new Demo();
		Demo d2=new Demo();
		IO.println(d1.getPriority());
		IO.println(d2.getPriority());
		
		d1.setPriority(8);
		d2.setPriority(9);
		IO.println(d1.getPriority());
		IO.println(d2.getPriority());
		d1.start();
		d2.start();
	}

}
