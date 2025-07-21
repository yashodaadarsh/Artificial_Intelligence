package org.adarsh.ManyToMany;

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
        l3.setRam(8);

        Alien a1 = new Alien();
        a1.setAid(100);
        a1.setAname("adarsh");
        a1.setTech("java");

        Alien a2 = new Alien();
        a2.setAid(101);
        a2.setAname("Yashoda");
        a2.setTech("OOPS");

        Alien a3 = new Alien();
        a3.setAid(102);
        a3.setAname("Sri Charan");
        a3.setTech("AI ML");

        a1.setLaptops(Arrays.asList(l1,l3));
        a2.setLaptops(Arrays.asList(l2,l1));
        a3.setLaptops(Arrays.asList(l2));

        l1.setAliens(Arrays.asList(a1,a2));
        l2.setAliens(Arrays.asList(a2,a3));
        l3.setAliens(Arrays.asList(a1));

        String resourse = "hibernate.changeTable&columnName.xml";
        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.ManyToMany.Alien.class)
                                                .addAnnotatedClass(org.adarsh.ManyToMany.Laptop.class)
                                                .configure(resourse)
                                                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(a1);
        session.persist(a2);
        session.persist(a3);


        transaction.commit();

        System.out.println(a1);

        sf.close();
    }
}
