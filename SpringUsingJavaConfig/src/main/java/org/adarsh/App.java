package org.adarsh;

import org.adarsh.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Computer dt = (Computer) context.getBean("lap" );
//        dt.compile();
//
//        Computer dt1 = (Computer) context.getBean("lap" );
//        dt1.compile();

        Alien alien = context.getBean(Alien.class);
        alien.code();
    }
}
