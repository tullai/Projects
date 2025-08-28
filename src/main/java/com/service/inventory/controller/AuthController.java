package com.service.inventory.controller;

import com.service.inventory.model.Users;
import com.service.inventory.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/*
 Controller for authentication service the API methods register, login and logout starts here
 */
@RestController
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    // TODO Validate user before registering him
    /*
        Registers a user, and stores the username and hashed password in mysql db
     */
    @PostMapping("/api/auth/register")
    public Users registerUser(@RequestBody Users user) {
        return authenticationService.registerUser(user);
    }

    /*
        login will generate and return JWT token which will be valid for some time
     */
    @PostMapping("/api/auth/login")
    public String login(@RequestBody Users user) {
        return authenticationService.verify(user);
    }
}
