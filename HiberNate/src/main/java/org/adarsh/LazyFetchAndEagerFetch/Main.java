package org.adarsh.LazyFetchAndEagerFetch;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("ROG");
        l1.setRam(16);

        Laptop l2 = new Laptop();
        l2.setLid(2);
        l2.setBrand("Dell");
        l2.setModel("XPS");
        l2.setRam(32);

        Laptop l3 = new Laptop();
        l3.setLid(3);
        l3.setBrand("Apple");
        l3.setModel("Macbook Air");
        l3.setRam(32);

        Alien a1 = new Alien();
        a1.setAid(100);
        a1.setAname("adarsh");
        a1.setTech("java");

        Alien a2 = new Alien();
        a2.setAid(101);
        a2.setAname("Yashoda");
        a2.setTech("oops");

        a1.setLaptops(Arrays.asList(l1,l3));
        a2.setLaptops(Arrays.asList(l2));


        String resourse = "hibernate.changeTable&columnName.xml";
        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.LazyFetchAndEagerFetch.Alien.class)
                                                .addAnnotatedClass(org.adarsh.LazyFetchAndEagerFetch.Laptop.class)
                                                .configure(resourse)
                                                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(a1);
        session.persist(a2);
        transaction.commit();


        // Doesn't perform the select query. Because the hibernate uses the l1 cache.
        // Here we are storing and fetching the same object with the same session variable so it will be present on the cache so it directly returns form the cache.

        Alien a4 = session.get(Alien.class,100);
        System.out.println(a4);

        session.close();

        Session session1 = sf.openSession();
        // It performs the select query when we use the new Session variable
        // By default it performs the lazy fetch. means it only fetch the laptop object when it is needed
        Alien a5 = session1.get(Alien.class,100);
        System.out.println(a5); // here we are using the laptop object to so it performs the eager fetch. we can change the fetch type in the annotation
        sf.close();
    }
}
