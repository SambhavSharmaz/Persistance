package org.example.persistance;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.jpa.HibernatePersistenceProvider;

import java.util.HashMap;

public class JpaUtil {

    public static EntityManagerFactory buildEntityManagerFactory() {

        CustomPersistance info = new CustomPersistance();

        return new HibernatePersistenceProvider()
                .createContainerEntityManagerFactory(info, new HashMap<>());
    }
}