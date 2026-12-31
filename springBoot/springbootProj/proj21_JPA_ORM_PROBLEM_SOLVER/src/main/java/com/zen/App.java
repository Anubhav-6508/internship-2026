package com.zen;

import com.zen.sbeans.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("StudentPU");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(new Student(501,"KK",89));
        em.getTransaction().commit();
        em.close();
        emf.close();
        System.out.println("Student Added");
    }
}
