package com.Prakhar.SpringSecurity1.Repository;

import com.Prakhar.SpringSecurity1.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer> {
    Users findByUsername(String username);


}
