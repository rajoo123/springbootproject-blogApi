package com.example.demo.repository;

import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface PostRepository extends JpaRepository<Post,Integer> {

    List<Post> findByUser(User user);

    List<Post> findByCategory(Category category);

//    for serach

    Page<Post> findByTitleContainingOrDescriptionContaining(
            String title,
            String description,
            Pageable pageable
    );


//     for pagination

    @Override
    Page<Post> findAll(Pageable pageable);

//    category filter with pagination
    //Page<Post> findByTitleContainingOrDescriptionContaining(String titleKeyword, String descKeyword, Pageable pageable);

//    Page<Post> findByCategory(Category category, Pageable pageable);




}
