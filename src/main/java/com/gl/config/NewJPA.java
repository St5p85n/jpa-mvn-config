package com.gl.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class NewJPA {
    public static EntityManagerFactory emf = Persistence.createEntityManagerFactory("config");
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
