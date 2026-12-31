package com.nit;

class Factor{
	int puriCount;
	boolean isAvailable;
	public synchronized void cook(int items) {
		if(isAvailable) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.puriCount=puriCount+items;
		System.out.println("Producer produce "+items);
        isAvailable=true;
		notify();
	}
	public synchronized void customer(int items) {
		if(!isAvailable) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.puriCount=puriCount-items;
		System.out.println("Consumer Consume "+items);
		isAvailable=false;
		notify();
	}
}

class Producer implements Runnable{
	Factor fact;
	
	public Producer(Factor fact) {
		super();
		this.fact = fact;
	}

	@Override
	public void run() {
		for(int i=0;i<10;i++) {
		fact.cook(i);
		}
	}
	
}

class Consumer implements Runnable{
	Factor fact;
	
	public Consumer(Factor fact) {
		this.fact = fact;
	}

	@Override
	public void run() {
		for(int i=0;i<10;i++) {
		fact.customer(i);
		}
	}
	
}

public class ITCDemo {
	public static void main(String[] args) {
		Factor fact=new Factor();
		new Thread(new Producer(fact)).start();
		new Thread(new Consumer(fact)).start();
	}

}
