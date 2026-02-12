package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.annotation.Generated;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    @Column(nullable = false)
//    private String role = "USER";

  @OneToMany(mappedBy = "user" ,cascade = CascadeType.ALL)
  @JsonIgnore
    private List<Post> posts = new ArrayList<>();

  @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(
     name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )

//    private List<Role> roles = new ArrayList<>();
    private Set<Role> roles = new HashSet<>();



}
