package de.iu.ghostnet.dao;

import de.iu.ghostnet.model.Geisternetz;
import de.iu.ghostnet.model.NetzStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

// bündelt alle Datenbankzugriffe für die Entität Geisternetz..
@ApplicationScoped
public class GeisternetzDAO {
    //legt ein neues Geisternetz in der Datenbank an
    public void speichern(Geisternetz netz) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction t = em.getTransaction();
        try {
            t.begin();
            em.persist(netz);
            t.commit();
        } catch (RuntimeException e) {
            if (t.isActive()) {
                t.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    //gibt Updates für den Status eines Geisternetzes in der Datenbank frei
    public Geisternetz aktualisieren(Geisternetz netz) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction t = em.getTransaction();
        try {
            t.begin();
            Geisternetz gespeichert = em.merge(netz);
            t.commit();
            return gespeichert;
        } catch (RuntimeException e) {
            if (t.isActive()) {
                t.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    //Liefert ein Geisternetz anhand seiner ID (oder null).
    public Geisternetz findeNachId(Long id){
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Geisternetz.class, id);
        } finally {
            em.close();
        }
    }
    //Liefert alle Netze, die noch zu bergen sind (Gemeldet oder Bergung bevorstehend).
    public List<Geisternetz> findeNochZuBergende(){
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("Select g from Geisternetz g " + "LEFT JOIN FETCH g.meldendePerson LEFT JOIN FETCH g.bergendePerson "
                  + "WHERE g.status IN : offen ORDER BY g.gemeldetAm DESC", Geisternetz.class)
                    .setParameter("offen", List.of(NetzStatus.GEMELDET, NetzStatus.BERGUNG_BEVORSTEHEND))
                    .getResultList();
        } finally {
            em.close(); 

        }
    }
}
