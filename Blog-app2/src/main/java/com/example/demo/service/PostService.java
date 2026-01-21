package com.example.demo.service;

import com.example.demo.payloads.PostDto;
import com.example.demo.payloads.ResponseDto;

import java.util.List;

public interface PostService {

//  for creating Post

    public PostDto createPost(PostDto postDto,Integer userId, Integer categoryId);

//    for updating post
    public PostDto updatepost(PostDto postDto, Integer postId);

//    for deleting
    public void deletePost(Integer postId);
//       get Post By Id
    PostDto getPostById(Integer postId);

//   Get Post By category id
 List<PostDto> getPostByCategoryId(Integer categoryId);
//   Get post By user Id
 List<PostDto> getPostByUserId(Integer userId);
//  Gel All Post
  ResponseDto getAllPosts(Integer pageNumber,Integer pageSize ,String sortBy, String Dir);

 //List
    // <PostDto> searchPost(String keyword);
// for signle searching
 //ResponseDto searchPost(String keyword,String pageNumber,String pageSize,String sortBy,String Dir);

    ResponseDto searchPosts(
            String keyword, Integer pageNumber, Integer pageSize, String sortBy, String dir);
}
