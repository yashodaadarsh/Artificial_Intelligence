package org.adarsh.OneToMany_And_ManyToOne;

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

        Alien a1 = new Alien();
        a1.setAid(100);
        a1.setAname("adarsh");
        a1.setTech("java");
        a1.setLaptops(Arrays.asList(l1,l2));

        l1.setAlien(a1);
        l2.setAlien(a1);

        String resourse = "hibernate.changeTable&columnName.xml";
        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.OneToMany_And_ManyToOne.Alien.class)
                                                .addAnnotatedClass(org.adarsh.OneToMany_And_ManyToOne.Laptop.class)
                                                .configure(resourse)
                                                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(a1);
        transaction.commit();

        System.out.println(a1);

        sf.close();
    }
}
