package org.adarsh.Update;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class Main {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();

        Student s1 = new Student();
        s1.setId(103);
        s1.setName("YASHODA SRICHARAN");
        s1.setMarks(979);

        Session session = sf.openSession();


//        it acts as saveOrUpdate. If data doesn't present it will save it. If present it will update the data
        session.merge(s1);
        Transaction transaction = session.beginTransaction();
        transaction.commit();

        sf.close();
    }
}