package com.BasicAuth.SpringSecurityBasicAuth.Service;

import com.BasicAuth.SpringSecurityBasicAuth.Models.User;
import com.BasicAuth.SpringSecurityBasicAuth.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("in userdetailservice");
        UserDetails user = userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User Not Found"));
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
        return userRepository.save(user);
    }
}
