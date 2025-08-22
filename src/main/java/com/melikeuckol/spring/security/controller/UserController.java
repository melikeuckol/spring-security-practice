package com.melikeuckol.spring.security.controller;

import com.melikeuckol.spring.security.models.User;
import com.melikeuckol.spring.security.repository.UserRepository;
import com.melikeuckol.spring.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    UserService userService;


    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login (@RequestBody User user){
        return userService.verify(user);
    }


}
