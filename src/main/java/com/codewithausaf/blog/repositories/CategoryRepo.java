package com.codewithausaf.blog.repositories;

import com.codewithausaf.blog.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
