package org.adarsh.HQL;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;


public class Main {
    public static void main(String[] args) {
//        Laptop l1 = new Laptop();
//        l1.setLid(4);
//        l1.setBrand("Asus");
//        l1.setModel("Strix");
//        l1.setRam(32);


        SessionFactory sf = new Configuration().addAnnotatedClass(org.adarsh.HQL.Alien.class)
                                                .addAnnotatedClass(org.adarsh.HQL.Laptop.class)
                                                .configure()
                                                .buildSessionFactory();
        Session session = sf.openSession();

        // select * from laptop -> SQL
        // from Laptop -> HQL

        //Now I want to fetch all the data
        String hql = "from Laptop";
        Query query = session.createQuery(hql);
        List<Laptop> list = query.getResultList();
        System.out.println(list);


        // Fetching the data related to the Asus Brand
        String brand = "Asus";
        hql = "from Laptop where brand = ?1 ";
        Query query1 = session.createQuery(hql);
        query1.setParameter(1,brand);
        List<Laptop> list1 = query1.getResultList();
        System.out.println(list1);

        // fetching only selected columns
        Query query2 = session.createQuery("select model from Laptop where brand = ?1");
        query2.setParameter(1,brand);
        List<String> list2 = query2.getResultList();
        System.out.println(list2);

        // fetching 2 or more columns
        Query query3 = session.createQuery("select model,ram from Laptop where brand = ?1");
        query3.setParameter(1,brand);
        List<Object[]> list3 = query3.getResultList();
        list3.forEach( n -> System.out.println(Arrays.toString(n) ) );

        for( Object[] data : list3 ){
            System.out.println( (String) data[0] + " " + (int) data[1] );
        }

        session.close();

        sf.close();
    }
}
