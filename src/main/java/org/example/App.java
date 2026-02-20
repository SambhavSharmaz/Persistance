package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.example.persistance.JpaUtil;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf = JpaUtil.buildEntityManagerFactory();

        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        System.out.println("JPA Started Without persistence.xml!");

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}