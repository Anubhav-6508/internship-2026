package com.zen.sbean;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("wish")
@Scope("prototype")
public class WishMesgGen {
   LocalDateTime ldt;

   @Value("${pre.id}")
   int id;
   @Value("${pre.name}")
   String name;
   public WishMesgGen(LocalDateTime ldt) {
	super();
	this.ldt = ldt;
   }
   
   
   public String mesg() {
	   int hour = ldt.getHour();
	   if(hour>=12) return id+" Good Afternoon"+name;
	   return id+" Good Night "+name;
   }
   
}
