package com.codewithausaf.blog.repositories;

import com.codewithausaf.blog.entities.Category;
import com.codewithausaf.blog.entities.Post;
import com.codewithausaf.blog.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Integer> {

    List<Post> findByUser(User user);
    List<Post> findByCategory(Category category);
    List<Post> findByTitleContaining(String keywords);
}

