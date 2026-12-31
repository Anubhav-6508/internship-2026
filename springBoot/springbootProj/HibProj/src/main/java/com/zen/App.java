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
		Configuration cfg = null;
		SessionFactory sf = null;
		Session ss = null;
		Student std=new Student();
		cfg = new Configuration();
		cfg.configure("com/zen/xmlconfig/hibernate.cfg.xml");
		sf = cfg.buildSessionFactory();
		ss = sf.openSession();
		Transaction bt = ss.beginTransaction();
		List<Student> resultList = ss.createSelectionQuery
		("FROM Student",Student.class).getResultList();
		resultList.forEach(System.out::println);
		bt.commit();
		ss.close();
		sf.close();
	}
}





//std.setId(103);
//std.setName("Anubhav");
//std.setMarks(60);
//Transaction bt = ss.beginTransaction();
//ss.persist(std);
//bt.commit();
//ss.close();
//sf.close();
//System.out.println("Record Added Succesfully..");


//if(student!=null) {
//	ss.remove(student);
//	System.out.println("Deleted Succesfully..");
//}
//bt.commit();
//ss.close();
//sf.close();



//Student student = ss.find(Student.class,102);
//if(student!=null) {
//	student.setMarks(50);
//	student.setName("kumar");
//}
//bt.commit();
//ss.close();
//sf.close();
