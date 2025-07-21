package org.adarsh.ChangeTableAndColumnName;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.sound.midi.Track;

public class Main {
    public static void main(String[] args) {
        Alien alien = new Alien();
        alien.setAid(100);
        alien.setAname("adarsh");
        alien.setTech("Java");

        String resourse = "hibernate.changeTable&columnName.xml";
        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.ChangeTableAndColumnName.Alien.class).configure(resourse).buildSessionFactory();

        Session session = sf.openSession();
        session.persist(alien);
        Transaction transaction = session.beginTransaction();
        transaction.commit();

        session.close();
        sf.close();
    }
}
