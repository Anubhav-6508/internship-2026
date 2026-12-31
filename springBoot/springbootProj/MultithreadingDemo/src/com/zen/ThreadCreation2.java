package com.zen;

public class ThreadCreation2 implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread-0 --> "+i);
		}
		System.out.println(Thread.currentThread().getName());
		
	}
//	
//	 public Thread(Runnable task) {
//	        this(null, null, 0, task, 0);
//	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThreadCreation2 t=new ThreadCreation2();
		Thread t1=new Thread(t);
		 t1.start();
		for(int i=0;i<10;i++) {
			System.out.println("MAIN--> "+i);
		}
		System.out.println(Thread.currentThread().getName());
		
		
		
	}


}




// how may way we create a thread
//--> 1. extending Thread class
//--> 2. implementing Runnable interface

//Which one you will choose
//--> we will Runnable Interface
//    suppose ,
//    if i have extends some another class
//    then java doesn't supple muliple inhitance
//    so i will Runnable Interface 




// --> implements Runnable Interface
// --> we will run()
// --> Create Object Runnable child class(ThreadCreation2)
// --> we Create Object Thread Class
// --> //public Thread(Runnable task)--> Runnable r=new ThreadCreation2();
// --> then call start method  -> jVM->new Thread --> run()


