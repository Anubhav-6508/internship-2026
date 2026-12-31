package com.zen;

public class MultithreadCreation {
	
	static void m1() {
		System.out.println("hello...");
		System.out.println(Thread.currentThread().getName());
	}
	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		m1();
	}
}

// Thread  creation

// Multitasking:
  // when two application does indivial work at Time is
  //  called Multitasking




//   -> suppose 
// array--200 data
// --> input // ow 
