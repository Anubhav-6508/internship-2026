package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.managment.Student;
import com.zen.managment.StudentService;

public class EmpMngMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class);
		StudentService bean = ctx.getBean(StudentService.class);
		bean.register(new Student(1,"Aj","Aj@123",101));
		bean.register(new Student(2,"rj","rj@123",103));
		bean.register(new Student(3,"kj","kj@123",102));
		bean.register(new Student(4,"jj","jj@123",104));
		bean.register(new Student(5,"dj","dj@123",101));
		
		bean.display();
	}

}
