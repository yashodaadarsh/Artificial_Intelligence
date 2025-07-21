package com.adarsh.spring_security_demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;


    @Bean
    public AuthenticationProvider authProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(getEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain( HttpSecurity http ) throws Exception {
        http.csrf(customizer-> customizer.disable() );
        http.authorizeHttpRequests(request->request
                                            .requestMatchers("register" , "login")
                                            .permitAll().anyRequest().authenticated());
//        http.formLogin(Customizer.withDefaults()); // for browser form
        http.httpBasic(Customizer.withDefaults()); // for postman
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // new session is created every time
        // in stateless we don't need to pass the csrf token. Because every session is new
        return http.build();
    }


    @Bean
    public BCryptPasswordEncoder getEncoder(){
        return new BCryptPasswordEncoder(12);
    }


    @Bean
    public AuthenticationManager getAuthManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // it is for checking with the static username and password
//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user = User
//                            .withDefaultPasswordEncoder()
//                            .username("adarsh")
//                            .password("chary")
//                            .roles("USER")
//                            .build();
//
//        UserDetails admin = User
//                .withDefaultPasswordEncoder()
//                .username("adarshchary")
//                .password("chary123")
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user,admin);
//    }

}
