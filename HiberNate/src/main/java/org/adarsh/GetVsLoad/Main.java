package org.adarsh.GetVsLoad;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {


        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.GetVsLoad.Laptop.class)
                                                .configure()
                                                .buildSessionFactory();
        Session session = sf.openSession();

        // get uses the concept of eager fetching( loading here )
        // it means it fires the sql query even we are not using the data
        Laptop laptop = session.get( Laptop.class , 2 );
        // Get method returns if data doesn't found in the database
        System.out.println(laptop);
        session.close();

        // Opening new session because the data will be their in the L1 cache of the old session
        Session session1 = sf.openSession();
        //Load method uses the concept of the lazy fetching( loading here )
        // It means it fires the sql query when we use the data
        Laptop laptop1 = session1.load( Laptop.class , 2 );
        // Fires the sql query only when we use the data
        // Here we are fetching the data so the query fires
        // If object doesn't found it gives ObjectNotFoundException
        System.out.println(laptop1);

        // The load method is deprecated. So instead of load we can use byid().getReference() method

        // Create new session and check it works same as the load method which is deprecated
        Laptop laptop2 = session1.byId(Laptop.class).getReference(2);
        // If object doesn't found it gives ObjectNotFoundException same as load method
        System.out.println(laptop2);

        session1.close();

        sf.close();
    }
}
