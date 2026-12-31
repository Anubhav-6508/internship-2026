package com.zen;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.zen.pojo.Student;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
       Configuration cfg=new Configuration();
       Student std=new Student();
       SessionFactory sf=null;
       cfg.configure("com/zen/xmlconfig/hibernate.cfg.xml");
       sf=cfg.buildSessionFactory();
       Session os = sf.openSession();
       Transaction bt = os.beginTransaction();
     std.setId(104);
     std.setMarks(90);
     std.setName("ANITHA");
     os.persist(std);
     bt.commit();
     os.close();
     sf.close();
       os.close();
       sf.close();
    }
    
   
}


//if(std!=null) {
//	   os.remove(std);
//	   System.out.println("Student Deleted Succesfully..");
//}

//std.setMarks(65);
//os.merge(std);



