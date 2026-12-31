package com.zen;

class Factory {
	int puriCount;
	boolean isPresent;
	
	public synchronized void producer(int puri) {
		if (isPresent) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		puriCount = puriCount + puri;
		System.out.println("Created puri : "+puri);
		isPresent = true;
		notify();
	}

	public synchronized void consumer(int puri) {
		if (!isPresent) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		puriCount = puriCount - puri;
		System.out.println("Puri Consumed :"+puri);
		isPresent = false;
		notify();
	}

}

class Producer implements Runnable{
     Factory factory;

	public Producer(Factory factory) {
		super();
		this.factory = factory;
	}

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			factory.producer(i);
		}
		
	}
	
}


class Consumer implements Runnable{
    Factory factory;
    
	public Consumer(Factory factory) {
		super();
		this.factory = factory;
	}

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			factory.consumer(i);
		}
		
	}
	
}
public class ITC {

	public static void main(String[] args) {
		Factory fact=new Factory();
		 new Thread(new Producer(fact)).start();
		 new Thread(new Consumer(fact)).start();

	}

}
