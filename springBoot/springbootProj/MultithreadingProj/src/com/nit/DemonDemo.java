package com.nit;

public class DemonDemo extends Thread{
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0;i<10;i++) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		System.out.println("DemonDemo.main()");
		DemonDemo dd=new DemonDemo();
		dd.setDaemon(true);
		dd.start();
		//dd.setDaemon(true);
		IO.println(dd.threadId()+
				" \n"+dd.getName()+" \n"+
				dd.getPriority()+"\n"+
				dd.isDaemon()+" \n"+
				dd.getThreadGroup()+" \n"+
				dd.getState());
		System.out.println(dd);
	}

}

