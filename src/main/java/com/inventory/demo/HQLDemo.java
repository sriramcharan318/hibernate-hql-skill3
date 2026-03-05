package com.inventory.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.util.HibernateUtil;
import com.inventory.loader.ProductDataLoader;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // insert sample data
            ProductDataLoader.loadSampleProducts(session);

        } finally {
            session.close();
            factory.close();
        }
    }
}