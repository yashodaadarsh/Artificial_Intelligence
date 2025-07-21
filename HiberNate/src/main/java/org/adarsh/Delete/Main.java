package org.adarsh.Delete;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Main {
    public static void main(String[] args) {
        SessionFactory sf = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();

        Student s1 = new Student();
        s1.setId(100);
        s1.setName("adarsh");
        s1.setMarks(100);

        Session session = sf.openSession();
        session.remove(s1);
        Transaction transaction  = session.beginTransaction();
        transaction.commit();

        session.close();
        sf.close();
    }
}