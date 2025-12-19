package com.codewithausaf.blog.repositories;

import com.codewithausaf.blog.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByEmail(String email);
    User findByName(String name);
//    User find
}
