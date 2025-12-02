package com.emailjpa.data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBUtil {

    private static final EntityManagerFactory emf
            = Persistence.createEntityManagerFactory("emailPU");

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
