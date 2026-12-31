package com.zen;

public class Main{
	public static void main(String[] args) {
		Printer p1=Printer.creatrInstance();
		Printer p2=Printer.creatrInstance();
		
		System.out.println(p1.hashCode());
		System.out.println(p2.hashCode());
		System.out.println(p1.hashCode()==p2.hashCode());
	//	p.m1();
		
	}
}


class Printer {

	private static Printer instance;
	private Printer() {
		super();
		System.out.println("Printer.Printer()");
	}
	
	public static Printer creatrInstance() {
		if(instance==null) {
			instance=new Printer();
			System.out.println("Printer.creatrInstance()");
		}
		return instance;
	}
	
	public void m1() {
		System.out.println("Printer.m1()");
	}
	
}
