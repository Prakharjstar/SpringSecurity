package com.Prakhar.SpringSecurity1.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String greet(HttpServletRequest request){
        return " Welcome to the Spring Securtiy Classes" +request.getSession().getId();
    }
}
