package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.annotation.Generated;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user1")
public class User {
   @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name = "username", nullable=false)
    private String name;
    private String email;
    private String password;
    private String about;

  @OneToMany(mappedBy = "user" ,cascade = CascadeType.ALL)
  @JsonIgnore
    private List<Post> posts = new ArrayList<>();

}
