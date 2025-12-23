package com.codewithausaf.blog.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
//import javax.persistence.Entity

@Entity
@Table(name="users")
@NoArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_name", nullable = false,length = 100)
    private String name;
    @Column(name = "user_email", nullable = false, unique = true)
    private String email;
    @Column(name = "user_password", nullable = false)
    private String password;
    private String about;

    // This is the Inverse side of entity-to-entity relationship. It has mappedBy details just to signify the relationship
    // Inverse side does not control the foreign key column
    // Owning side is Post class (i.e. Post class owns the foreign key column in this relationship)
    // This relationship is managed by user field present in Post class
    // One user has many Posts
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Post> posts=new ArrayList<>();

    // This is the Inverse side of entity-to-entity relationship. It has mappedBy details just to signify the relationship
    // Inverse side does not control the foreign key column
    // Owning side is Comment class (i.e. Comment class owns the foreign key column in this relationship)
    // This relationship is managed by user field present in Comment class
    // One user  has many comments
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<Comment> comments=new HashSet<Comment>();
}
