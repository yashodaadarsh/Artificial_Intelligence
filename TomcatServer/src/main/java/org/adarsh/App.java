package org.adarsh;


import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;



public class App
{
    public static void main( String[] args ) throws LifecycleException {
        System.out.println( "Hello World!" );
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);

//        Context context = tomcat.addContext("" , null);
//        Tomcat.addServlet( context ,"HelloServlet", new HelloServlet());
//        context.addServletMappingDecoded("/hello" , "HelloServlet");


        try {
            tomcat.start();
            System.out.println("Tomcat started successfully.");
        } catch (Exception e) {
            System.err.println("Tomcat failed to start:");
            e.printStackTrace();
        }

//        tomcat.getServer().await();
    }
}
