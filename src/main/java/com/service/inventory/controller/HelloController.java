package com.service.inventory.controller;

import com.service.inventory.model.Users;
import com.service.inventory.repository.UserRepository;
import com.service.inventory.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private HelloService helloService;

    @GetMapping("/")
    public String greet(){
        return "Hello World!!";
    }

    @PostMapping("/createUser")
    public String create(@RequestBody Users user) {
        helloService.saveUser(user);
        return "User Created in DB";
    }
}
