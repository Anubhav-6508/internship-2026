package com.zen;

public class ThreadFileds extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		//super.run();
		
	}
	public static void main(String[] args) {
		ThreadFileds tf=new ThreadFileds();
		tf.start();
		tf.setName("ANITHA");
		tf.setPriority(7);
		IO.println(""+tf.threadId()
		+" "+tf.getName()+tf.getPriority()+tf.getState()+
		" "+tf.getThreadGroup()
		+" "+tf.isDaemon());
		
		
	}

}
