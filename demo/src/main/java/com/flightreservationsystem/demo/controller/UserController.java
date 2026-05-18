package com.flightreservationsystem.demo.controller;

import com.flightreservationsystem.demo.entity.User;
import com.flightreservationsystem.demo.security.JwtUtil;
import com.flightreservationsystem.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")

public class UserController {

    @Autowired
    public UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                      @RequestParam String password) {

        User user = userService.login(username, password);

        if(user != null) {

            return JwtUtil.generateToken(username);
        }
        return "Invalid Credentials";
    }
}
