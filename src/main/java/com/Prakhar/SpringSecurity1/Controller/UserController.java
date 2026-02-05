package com.Prakhar.SpringSecurity1.Controller;


import com.Prakhar.SpringSecurity1.Entity.Users;
import com.Prakhar.SpringSecurity1.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        return userService.RegisterUser(user);

    }
        @GetMapping("/users")
        public List<Users>  seeAllUsers(){
            return userService.allUsers();

        }




    }


