package org.adarsh.Insert;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setId(106);
        s1.setName("chintu yashoda");
        s1.setMarks(960);

        Configuration cfg = new Configuration();
        String resourse = "hibernate.cfg.xml";
        cfg.addAnnotatedClass(org.adarsh.Insert.Student.class);
        cfg.configure(resourse); // Loads the xml file for configuration with database

//        can optimize the above three lines to a single line
//        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.Insert.Student.class).configure().buildSessionFactory();


        // need to add configuration to the Student Class . We can use it here or we can make configuration in the xml file
        // In this we are configing here by adding annotation class

        SessionFactory sf = cfg.buildSessionFactory(); // use it once per database. Using it we can create multiple session
        Session session = sf.openSession(); // Use it any number of times

        //save method is deprecated.So we can use persist method
        session.save(s1);



        // By acid properties to save the data we need to commit
        Transaction transaction = session.beginTransaction();
        transaction.commit();

        // close the resources
        session.close();
        sf.close();

    }
}