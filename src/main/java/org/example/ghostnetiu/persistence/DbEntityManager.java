package org.example.ghostnetiu.persistence;

import org.example.ghostnetiu.entity.BergendePerson;
import org.example.ghostnetiu.entity.GeisterNetz;
import org.example.ghostnetiu.entity.Person;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;
import javax.persistence.*;
import java.util.List;

@Named
@ApplicationScoped
public class DbEntityManager {

    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("ghostnet");

    public List<GeisterNetz> getAllGeisterNetze(){
        EntityManager em = emf.createEntityManager();
        List<GeisterNetz> geisterNetze = em.createQuery("select g from GeisterNetz g").getResultList();
        em.close();
        return geisterNetze;
    }

    public List<BergendePerson> getAllBergendePersonen(){
        EntityManager em = emf.createEntityManager();
        List<BergendePerson> personen =
                em.createQuery("select p from BergendePerson p").getResultList();
        em.close();
        return personen;
    }


    public GeisterNetz getGeisterNetz(int id){
        EntityManager em = emf.createEntityManager();
        GeisterNetz g = em.find(GeisterNetz.class, id);
        em.close();
        return g;
    }

    public void updateGeisterNetzMitPerson(GeisterNetz geisterNetz, Person person){
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        em.persist(person);
        em.merge(geisterNetz);
        t.commit();
        em.close();
    }

    public void updateGeisterNetz(GeisterNetz geisterNetz) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();
        em.merge(geisterNetz);
        t.commit();

        em.close();
    }

    public void persistGeisternetz(GeisterNetz geisterNetz, Person person){
        EntityManager em = emf.createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();
        em.persist(geisterNetz);
        em.persist(person);
        t.commit();
        em.close();
    }


}
