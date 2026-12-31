package com.zen;

public class ThreadCreationAwarence extends Thread {
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("ThreadCreationAwarence.run()");
	}
	public static void main(String[] args) {
		System.out.println("Main Start");
		ThreadCreationAwarence tca=new ThreadCreationAwarence();
		
		IO.println(tca.getState());
		tca.start();
		//.start();
		IO.println(tca.getState());
		System.out.println("Main End");
	}

}
