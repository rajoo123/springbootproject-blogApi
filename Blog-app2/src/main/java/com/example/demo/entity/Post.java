package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "post")

public class Post {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer post_id;
private String title;
private String description;

//realtion for uer

@ManyToOne(fetch = FetchType.LAZY)
 @JoinColumn(name = "user_id",nullable = false )
  private User user;

//relation for category

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id",nullable = false)
    private Category category;
    @OneToMany(mappedBy = "post", cascade =  CascadeType.ALL)
    private Set<Comment> comments  = new HashSet<>();

}
