package de.iu.ghostnet.dao;

import de.iu.ghostnet.model.Person;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

//Data Access Object (DAO) für die Entität Person. Enthält Methoden zum Speichern, Aktualisieren, Löschen und Abfragen von Personen in der Datenbank.

@ApplicationScoped
public class PersonDAO {
    //speichert eine neue Person in der Datenbank
    public Person speichern(Person person) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction t = em.getTransaction();
        try {
            t.begin();
            em.persist(person);
            t.commit();
            return person;
        } catch (RuntimeException e) {
            if (t.isActive()) {
                t.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    //Sucht eine Person über Name, Email und Telefonnummer. Gibt null zurück, wenn keine Person gefunden wurde.
    }
        public Person suchen(String name, String email, String telefonnummer) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT p FROM Person p WHERE p.name = :name "
                    + "AND p.telefonnummer = :telefonnummer AND "
                    + (email == null ? "p.email IS NULL" : "p.email = :email");
            var abfrage = em.createQuery(jpql, Person.class)
                    .setParameter("name", name)
                    .setParameter("telefonnummer", telefonnummer);
            if (email != null) {
                abfrage.setParameter("email", email);
            }
            List<Person> treffer = abfrage.getResultList();
            return treffer.isEmpty() ? null : treffer.get(0);
        } finally {
            em.close();
        }
    }
    }
    

