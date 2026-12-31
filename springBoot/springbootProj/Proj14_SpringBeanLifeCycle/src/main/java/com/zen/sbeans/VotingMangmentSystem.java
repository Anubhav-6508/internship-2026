package com.zen.sbeans;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class VotingMangmentSystem {
	
	
	static {
		System.out.println("VotingMangmentSystem.enclosing_method()");
	}
	
	
   private VotingMangmentSystem() {
		super();
		// TODO Auto-generated constructor stub
		System.out.println("VotingMangmentSystem.VotingMangmentSystem()");
	}

   @Value("${per.age}")
	int age;
   @Value("${per.name}")
	String name;
   Date date;
   
      @PostConstruct
      public void VoteInit() throws IllegalAccessException  {
    	  System.out.println("VotingMangmentSystem.VoteInit()");
    	  if(age<0 || age>=120  || name==null || name=="") {
    		  throw new IllegalAccessException("Give Correct Info");
    		 // System.out.println("Give Correct Info");
    	  } 
    	  date=new Date();
      }
     
     
      public String isEligibleToVote() {
    	  System.out.println("VotingMangmentSystem.isEligibleToVote()");
    	  return (age>18)?name+" is Eligible To Vote "+date: name +" is not Eligible To Vote "+date;
      }
      
      @PreDestroy
      public void voteDestroy() {
		    	  age=0;
		    	  name=null;
		    	  date=null;
	    	  System.out.println("VotingMangmentSystem.voteDestroy()");
      }
}
