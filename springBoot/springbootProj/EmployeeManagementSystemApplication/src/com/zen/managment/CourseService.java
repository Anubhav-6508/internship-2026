package com.zen.managment;

import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.stereotype.Component;
@Component
public class CourseService {

	ArrayList<Course> alc=new ArrayList<Course>();
	
	public void addCourse() {
		alc.add(new Course(101, "java",30000.0));
		alc.add(new Course(102, "C",3000.0));
		alc.add(new Course(103, "c++",2000.0));
		alc.add(new Course(104, ".net",25000.0));
		alc.add(new Course(105, "python",25000.0));	
	}
	public void display() {
		Iterator<Course> it=alc.iterator();
		while(it.hasNext()) {
			Course next = it.next();
			System.out.println(next);
		}
	}
	
	public Course findById(int id) {
		for(Course c:alc) {
			if(c.getCourseld()==id) {
				return c;
			}
		}
		return null;
	}
}
