package com.service.inventory.service;

import com.service.inventory.model.Users;
import com.service.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {


    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepository.findByUserName(username);
        if(user == null) {
            throw new UsernameNotFoundException("User Not Found!");
        }
        return User
                .withUsername(user.getUserName())
                .password(user.getPassword())
                .roles(user.getRoleType())
                .build();
    }

    public Users getUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepository.findByUserName(username);
        if(user == null) {
            throw new UsernameNotFoundException("User Not Found!");
        }
        return user;
    }
}
