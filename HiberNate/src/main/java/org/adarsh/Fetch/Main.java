package org.adarsh.Fetch;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SessionFactory sf = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();
        Session session = sf.openSession();

        Student stu = null;
        // Passing the type and the primary key of the object
        stu = session.get(Student.class,100);
        // Later we will how to fetch the date based on any column


//        if data doesn't found in the database it will return null. So need to use the Exception handling
        System.out.println(stu);

        sf.close();
        session.close();
    }
}