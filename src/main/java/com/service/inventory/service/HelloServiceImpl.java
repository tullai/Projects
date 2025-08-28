package com.service.inventory.service;

import com.service.inventory.model.Users;
import com.service.inventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HelloServiceImpl implements HelloService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public String saveUser(Users user) {
        userRepository.save(user);
        return "Created User";
    }
}
