package com.zen;

final class A1 implements SInterface{

	@Override
	public String m1() {
		return "A.m1()";
	}
	

}
non-sealed class B implements SInterface {

	@Override
	public String m1() {
		return"B.m1()";
	}
	
}

class C extends B{
	@Override
	public String m1() {
		return"C.m1()";
	}
}
public class A {
	public static void main(String[] args) {
		IO.println(m5(new A1()));
	}
	
	public static String m5(Object obj) {
		
	    return switch(obj) {
		   case A1 a->{
			    System.out.println("I in Case A");
			   yield a.m1();
		   }
		   case B b-> b.m1();
		   default -> throw new IllegalArgumentException("Unexpected value: " + obj);
		};
	}
}