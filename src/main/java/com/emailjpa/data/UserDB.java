package com.emailjpa.data;

import com.emailjpa.models.User;
import jakarta.persistence.*;

import java.util.List;

public class UserDB {

    public static void insert(User user) {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public static List<User> getAll() {
        EntityManager em = DBUtil.getEmFactory().createEntityManager();
        String qString = "SELECT u FROM User u";

        TypedQuery<User> q = em.createQuery(qString, User.class);

        List<User> users = null;
        try {
            users = q.getResultList();
        } finally {
            em.close();
        }
        return users;
    }
}
