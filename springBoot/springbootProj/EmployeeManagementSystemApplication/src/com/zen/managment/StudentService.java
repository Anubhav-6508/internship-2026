package com.zen.managment;

import com.zen.config.AppConfig;
import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class StudentService {
	private final AppConfig appConfig;
	@Autowired
	CourseService courseService;
	ArrayList<Student> als=new ArrayList<Student>();

	StudentService(AppConfig appConfig) {
		this.appConfig = appConfig;
	}
	
	public void register(Student std) {
		courseService.addCourse();
		Course byId = courseService.findById(std.getCourseId());
		if(byId==null) {
			System.out.println("Invalid Course Id");
			return;
		}
		als.add(std);
		
	}
	
	public void display() {
		Iterator<Student> it=als.iterator();
		while(it.hasNext()) {
			Student next = it.next();
			System.out.println(next);
			IO.println(courseService.findById(next.getCourseId()) +"\n");
		}
		
	}
	
	
}
