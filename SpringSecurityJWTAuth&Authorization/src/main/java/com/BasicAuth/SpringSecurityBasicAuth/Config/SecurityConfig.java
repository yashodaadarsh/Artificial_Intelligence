package com.BasicAuth.SpringSecurityBasicAuth.Config;

import com.BasicAuth.SpringSecurityBasicAuth.Filters.JWTAuthenticationFilter;
import com.BasicAuth.SpringSecurityBasicAuth.Models.Permissions;
import com.BasicAuth.SpringSecurityBasicAuth.Service.CustomUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/register", "/login").permitAll()
                                //.requestMatchers("hello").hasRole("ADMIN") // role based authentication
                                //.requestMatchers("hello").hasAuthority("ROLE_ADMIN")
                                .requestMatchers(HttpMethod.GET,"/test/**").hasAuthority(Permissions.WHETHER_READ.name())
                                .requestMatchers(HttpMethod.POST,"/test/**").hasAuthority(Permissions.WHETHER_WRITE.name())
                                .requestMatchers(HttpMethod.DELETE,"/test/**").hasAuthority(Permissions.WHETHER_DELETE.name()) // permission based authentication
                                // if thousands fo api are their in our application it is not good to add authorities to all api in the filter chain. To avoid it we need to use method security
                                .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    //    @Bean
//    public UserDetailsService userDetailsService(){
//        return new CustomUserDetailService();
//    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(12);
    }
    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService , PasswordEncoder passwordEncoder){
        System.out.println("Entered Authentication Manager");
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        System.out.println("Exit A  M");
        return new ProviderManager(daoAuthenticationProvider);
    }

    @Bean
    public JWTAuthenticationFilter jwtAuthenticationFilter(){
        return new JWTAuthenticationFilter();
    }

}
