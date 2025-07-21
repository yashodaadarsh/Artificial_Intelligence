package org.adarsh.OneToOne;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("ROG");
        l1.setRam(16);

        Alien a1 = new Alien();
        a1.setAid(100);
        a1.setAname("adarsh");
        a1.setTech("java");
        a1.setLaptop(l1);

        String resourse = "hibernate.changeTable&columnName.xml";
        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.OneToOne.Alien.class)
                                                .addAnnotatedClass(org.adarsh.OneToOne.Laptop.class)
                                                .configure(resourse)
                                                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(a1);
        transaction.commit();

        sf.close();
    }
}
