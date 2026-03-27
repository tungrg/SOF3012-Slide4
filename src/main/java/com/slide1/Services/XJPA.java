package com.slide1.Services;

import java.sql.Date;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.slide1.Entity.Favorite;
import com.slide1.Entity.User;
import com.slide1.Entity.Video;

public class XJPA {
    static EntityManagerFactory emf;
    static EntityManager entityManager;
    static {
        //quan ly ket noi toi database
        emf = Persistence.createEntityManagerFactory("polyoe");
        entityManager = emf.createEntityManager();
        
    }
    public static EntityManager getEntityManager() {
        return entityManager;
    }

}
