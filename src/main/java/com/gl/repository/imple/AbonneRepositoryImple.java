package com.gl.repository.imple;

import com.gl.config.JPAConfig;
import com.gl.exception.AbonneExist;
import com.gl.model.Abonnee;
import com.gl.repository.AbonneRepository;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class AbonneRepositoryImple implements AbonneRepository {
    private final JPAConfig jpaConfig;
    public AbonneRepositoryImple(JPAConfig jpaConfig) {
        this.jpaConfig = jpaConfig;
    }
    List<Abonnee> abonnees = new ArrayList<>();
    @Override
    public void saveAbonne(Abonnee ab) {
        EntityManager em = jpaConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(ab);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Abonnee getAbonneById(Long id) {
        try(EntityManager em = jpaConfig.getEntityManager()) {
            return em.find(Abonnee.class, id);
        }
    }

    @Override
    public List<Abonnee> findAllAbonne() {
        try(EntityManager em = jpaConfig.getEntityManager()) {
            return em.createQuery("SELECT a FROM Abonnee a", Abonnee.class).getResultList();
            //return em.createNamedQuery("Abonnee.findAll", Abonnee.class).getResultList();
        }
    }
}
