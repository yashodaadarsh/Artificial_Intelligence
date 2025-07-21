package org.adarsh.Level2CacheEhCache;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {


        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.Level2CacheEhCache.Laptop.class)
                                                .configure()
                                                .buildSessionFactory();
        Session session = sf.openSession();

        Laptop laptop = session.get(Laptop.class,2);
        System.out.println(laptop);
        session.close();

        //using 2nd session to achieve the 2nd level cache
        Session session1 = sf.openSession();
        Laptop laptop1 = session1.get(Laptop.class , 2 );
        System.out.println(laptop1);

        session1.close();

        sf.close();
    }
}
