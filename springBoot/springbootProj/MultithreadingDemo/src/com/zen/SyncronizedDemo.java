package com.zen;

class Account extends Thread{
	 int account=5000;
	@Override
	public void run() {
		System.out.println(withdraw(3000)+ Thread.currentThread().getName());

        
	}
	public synchronized int withdraw(int money) {
		  int bal = account;  
		try {
	        Thread.sleep(1000);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }

		account=bal-money;
		return account;
	}
}


public class SyncronizedDemo {
	public static void main(String[] args) {
		Account a1=new Account();
		Thread th1=new Thread(a1);
		Thread th2=new Thread(a1);
	//	System.out.println(a1.account);
		th1.start();
		th2.start();
		
	}
}
