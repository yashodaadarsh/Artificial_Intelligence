package org.adarsh.config;

import org.adarsh.Alien;
import org.adarsh.Computer;
import org.adarsh.Desktop;
import org.adarsh.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

   @Bean(name = "desktop")
   @Primary
    public Desktop desktop(){
        return new Desktop();
    }

//    @Bean(name = "lap")
    @Bean( name = {"lap","laptop"} )
    @Scope( value = "prototype")
    public Laptop laptop(){
       return new Laptop();
    }

    @Bean
    public Alien alien( @Qualifier("lap") Computer com){   // optional to put AutoWired annotation
       Alien obj = new Alien();
       obj.setAge(21);
       obj.setCom(com);
       return obj;
    }
}
