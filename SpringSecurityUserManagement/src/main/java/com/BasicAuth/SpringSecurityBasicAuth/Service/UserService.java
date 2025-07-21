package com.BasicAuth.SpringSecurityBasicAuth.Service;

import com.BasicAuth.SpringSecurityBasicAuth.Entity.RegisterUserRequest;
import com.BasicAuth.SpringSecurityBasicAuth.Entity.User;
import com.BasicAuth.SpringSecurityBasicAuth.Entity.UserResponse;
import com.BasicAuth.SpringSecurityBasicAuth.Repository.UserDetailsRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDetailsRepository userDetailsRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDetailsRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterUserRequest registerUserRequest){

        // TODO chech whether the user exit or not
        if( userDetailsRepository.findByUsername(registerUserRequest.getUsername()).isPresent() ){
            throw new RuntimeException("User Already Present");
        }
        // TODO encode the password
        User user = new User();
        user.setUsername( registerUserRequest.getUsername() );
        user.setRole(registerUserRequest.getRole());
        user.setPassword( passwordEncoder.encode(registerUserRequest.getPassword()) );
        // TODO Save the user
        User saved = userDetailsRepository.save(user);
        return new UserResponse( saved.getId() , saved.getUsername() , saved.getRole().name() );

    }

}
