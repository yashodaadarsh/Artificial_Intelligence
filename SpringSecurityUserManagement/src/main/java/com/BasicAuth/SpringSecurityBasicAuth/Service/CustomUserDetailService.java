package com.BasicAuth.SpringSecurityBasicAuth.Service;

import com.BasicAuth.SpringSecurityBasicAuth.Entity.User;
import com.BasicAuth.SpringSecurityBasicAuth.Repository.UserDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    @Autowired
    private UserDetailsRepository userDetailsRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("in userdetailservice");
        UserDetails user = userDetailsRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
        System.out.println(user.getUsername() + "   " + user.getPassword() + "   " + user.getAuthorities());
        return user;
    }

    @Autowired
    private PasswordEncoder encoder;

    public User save( User user ){
        System.out.println("Enter service");
        user.setPassword( encoder.encode(user.getPassword()) );
        System.out.println("Encoded password: " + user.getPassword());
        System.out.println("Leave service");
        return userDetailsRepository.save(user);
    }
}
