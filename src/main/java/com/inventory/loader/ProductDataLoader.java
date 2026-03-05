package com.inventory.loader;



import org.hibernate.Session;
import org.hibernate.Transaction;
import com.inventory.entity.Product;

public class ProductDataLoader {

    public static void loadSampleProducts(Session session) {

        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 75000, 10));
        session.save(new Product("Mouse", "Electronics", 1200, 50));
        session.save(new Product("Keyboard", "Electronics", 2500, 30));
        session.save(new Product("Monitor", "Electronics", 15000, 20));
        session.save(new Product("Desk Chair", "Furniture", 5000, 15));
        session.save(new Product("Desk Lamp", "Furniture", 800, 25));
        session.save(new Product("Notebook", "Stationery", 50, 200));
        session.save(new Product("Pen Set", "Stationery", 150, 100));

        tx.commit();

        System.out.println("Sample products inserted successfully!");
    }
}