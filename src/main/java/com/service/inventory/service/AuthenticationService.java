package com.service.inventory.service;

import com.service.inventory.model.Users;
import com.service.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
    User Authentication Service which is responsible for registering users
    and verifying their identity at the time of logging in.
    TODO: Add debug and info logs
 **/
@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private ApplicationContext context;

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);


    /**
        saves the user in users table, password is hashed and stored using bcrypt encoder
     **/
    public Users registerUser(Users user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    /**
        verify if the user is valid, if it is a  valid user returns a JWT token or else returns a generic
        failed to log in message
     **/
    public String verify(Users user) throws AuthenticationException {
        try {
            Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));

            if (authentication.isAuthenticated()) {
                Users authUser = context.getBean(MyUserDetailService.class).getUserByUsername(user.getUserName());
                return jwtService.generateToken(user.getUserName(), authUser.getRoleType());
            }
        } catch (Exception e) {
            System.out.println(e);
            return "Failed to login, Invalid user/password";
        }
        return "";
    }

    public String validateToken(String token) {
        return "";
    }


}


