package com.Prakhar.SpringSecurity1.Service;

import com.Prakhar.SpringSecurity1.Entity.Users;
import com.Prakhar.SpringSecurity1.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo repo;

    public Users RegisterUser(Users user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);

    }

    public List<Users> allUsers(){
        return repo.findAll();

    }



}
