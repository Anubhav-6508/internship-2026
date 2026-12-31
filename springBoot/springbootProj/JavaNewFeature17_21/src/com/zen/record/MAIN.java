package com.zen.record;

import java.util.ArrayDeque;
import java.util.SequencedCollection;

public class MAIN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Student std=new Student();
		Student std=new Student(101, "Anubhav", 54637829L);
//		 IO.println(std.Id());
//		 IO.println(std.name());
//		 IO.println(std.PhoneNo());
		 std=new Student(101, "Anubhav", 77777992l);
		 IO.println(std.Id());
		 IO.println(std.name());
		 IO.println(std.PhoneNo());
		 
		 var v= new ArrayDeque<String>();
		 v.add("10");
		 v.add("20");
		 v.add("40");
		 v.add("30");
		// v.forEach(System.out::println);
		 
		 m1(v);
		 
		 String str="""
		 		hodsnfn dkod,%s
		 		""".formatted("hi");
		 System.out.println(str);

	}
	
     static void m1(SequencedCollection<String> sc) {
    	  sc.forEach(System.out::println);
      }

}
