package com.zen;

public class Thread_3_State extends Thread{
	@Override
	public void run() {
		System.out.println("Run start");
		
			try {
				Thread.sleep(3000);
				 IO.println(getState());
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 IO.println(getState());
			System.out.println("Run Ends");
	
	}

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Main Start");
		Thread_3_State ts=new Thread_3_State();
		ts.start();
		IO.println(ts.getState());
		Thread.sleep(2000);
		IO.println(ts.getState());
		System.out.println("Main End");

	}

}
