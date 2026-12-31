package com.zen;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zen.config.AppConfig;
import com.zen.dao.EmpCrudOperation;
import com.zen.sbean.Employee;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
       AnnotationConfigApplicationContext acac=new AnnotationConfigApplicationContext(AppConfig.class);
       EmpCrudOperation bean = acac.getBean(EmpCrudOperation.class);
      // bean.viewAllEmp().forEach(System.out::println);
       Employee byId = bean.getById(101);
      System.out.println(byId);
    }
}


//String emp = bean.addEmp(new Employee(101,"ANITHA",50000,"IT"));
//String updateEmp = bean.updateEmp("HR",101);
//String removeEmp = bean.removeEmp(101);
//System.out.println(removeEmp);
//ArrayList<Employee> emp=new ArrayList<Employee>();
//emp.add(new Employee(101, "ANITHA",50000,"IT"));
//emp.add(new Employee(102, "TIGER",70000,"HR"));
//emp.add(new Employee(103, "LION",80000,"IT"));
//emp.add(new Employee(104, "MONKEY",90000,"HR"));
//emp.add(new Employee(105, "APPAMA",200000,"IT"));
//String all = bean.addALL(emp);
//System.out.println(all);
//
