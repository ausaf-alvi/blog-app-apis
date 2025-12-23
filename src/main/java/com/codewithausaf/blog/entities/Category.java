package com.codewithausaf.blog.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="categories")
@NoArgsConstructor
@Getter
@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cateqoryId;

    @Column(name="title", length = 100, nullable = false)
    private String categoryTitle;
    @Column(name = "description")
    private String categoryDescription;

    // This is the Inverse side of entity-to-entity relationship. It has mappedBy details just to signify the relationship
    // Inverse side does not control the foreign key column
    // Owning side is Post class (i.e. Post class owns the foreign key column in this relationship)
    // This relationship is managed by category field present in Post class
    // One category  has many posts
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Post> posts=new ArrayList<>();
}
