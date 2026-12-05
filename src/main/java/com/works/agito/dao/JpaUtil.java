package com.works.agito.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JpaUtil {

    private static final String PERSISTENCE_UNIT_NAME = "agitoPU";

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);

    private JpaUtil() {
        // Utility class, nesne oluşturulmasını engelle.
    }

    public static EntityManager getEntityManager() {
        if (!emf.isOpen()) {
            throw new IllegalStateException(
                    "EntityManagerFactory kapalı durumda!"
            );
        }

        return emf.createEntityManager();
    }

    public static void close() {
        if (emf.isOpen()) {
            emf.close();
        }
    }

}