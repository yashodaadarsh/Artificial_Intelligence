package com.BasicAuth.SpringSecurityBasicAuth.Controllers;

import com.BasicAuth.SpringSecurityBasicAuth.Models.AuthRequest;
import com.BasicAuth.SpringSecurityBasicAuth.Utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {


    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/login")
    public String generateToken(@RequestBody AuthRequest authRequest ){
        System.out.println("Entered");
        String username = authRequest.getUsername();
        String password = authRequest.getPassword();
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken( username , password )
        );
        System.out.println(authentication);
        try{
            if( authentication.isAuthenticated() ){
                String token = jwtUtil.generateToken(authRequest.getUsername());
                return "JWT Token Authenticated " + token ;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "JWT Authentication is failed";
    }
}
