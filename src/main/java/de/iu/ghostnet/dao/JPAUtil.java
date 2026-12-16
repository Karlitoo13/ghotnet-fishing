package de.iu.ghostnet.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

// einmalig die EntityManagerFactory aus der Persistence Unit "ghostnetPU" (siehe META-INF/persistence.xml) und liefert EntityManager.
public final class JPAUtil {
    private static EntityManagerFactory emf;
    private JPAUtil (){
    }

    public static synchronized EntityManager getEntityManager() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("ghostnetPU");
        }
        return emf.createEntityManager();
    }
    public static synchronized void close() {
        if (emf != null) {
            emf.close();
            emf = null;
        }
    } 
    
}

