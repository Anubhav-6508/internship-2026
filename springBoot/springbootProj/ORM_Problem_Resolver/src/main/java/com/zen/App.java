package com.zen;

import com.zen.pojo.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	EntityManagerFactory emf = Persistence.createEntityManagerFactory("StudentPU");
    	EntityManager em = emf.createEntityManager();
    	em.getTransaction().begin();
    	Student st1=new Student(709,"Anitha",90);
    	em.persist(st1);
    	em.getTransaction().commit();
    	em.close();
    	emf.close();
    }
}
