package com.example.demo.controller;

import com.example.demo.entity.Post;
import com.example.demo.payloads.PostDto;
import com.example.demo.payloads.ResponseDto;
import com.example.demo.service.CategoryService;
import com.example.demo.service.PostService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {
     @Autowired
    PostService postService;

 @PostMapping("/user/{userId}/categories/{categoryId}/posts")
     ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto,
                                        @PathVariable Integer userId,
                                        @PathVariable Integer categoryId) {
     PostDto savedpost=  this.postService.createPost(postDto,userId,categoryId);

     return new ResponseEntity<>(savedpost, HttpStatus.CREATED);

     }

     @PutMapping("/posts/{postId}")
    ResponseEntity<PostDto> updatepost(@RequestBody PostDto postDto,@PathVariable Integer postId) {
     PostDto savedpost=  this.postService.updatepost(postDto,postId);
     return new ResponseEntity<>(savedpost, HttpStatus.OK);

     }

@DeleteMapping("delete/{postdId}")

 ResponseEntity<String> deletepost(@PathVariable ("postdId") Integer postId) {
   this.postService.deletePost(postId);
   return  ResponseEntity.ok("Deleted Post Successfully");

}
@GetMapping("/post/{postId}")
    ResponseEntity<PostDto> getpost(@PathVariable("postId") Integer postId) {
   PostDto post=  this.postService.getPostById(postId);
   return new ResponseEntity<>(post, HttpStatus.OK);

}
//Get post by category

@GetMapping("category/{categoryId}")
ResponseEntity<List<PostDto>> getPostByCategoryId(@PathVariable("categoryId") Integer categoryId) {
     List<PostDto> postDtos= this.postService.getPostByCategoryId(categoryId);
     return new ResponseEntity<>(postDtos, HttpStatus.OK);


}
//get posts by user id
@GetMapping("user/{userId}")
    ResponseEntity<List<PostDto>> getPostByUserId(@PathVariable Integer userId) {
     List<PostDto> PostDtos = this.postService.getPostByUserId(userId);
     return new ResponseEntity<>(PostDtos, HttpStatus.OK);
}
@GetMapping("Allpost")
ResponseEntity <ResponseDto> getAllPosts(

        @RequestParam(value = "pageNumber",defaultValue = "0", required = false)Integer pageNumber,
        @RequestParam(value="pageSize",defaultValue = "1",required = false)Integer pageSize,
        @RequestParam(value = "sortBy",defaultValue = "postId",required = false) String sortBy,
        @RequestParam(value = "Dir",defaultValue = "asc")String sortDir

) {
//     ResponseDto responseDto= this.postService.getAllPosts(pageNuber,pageSize);
//    return new ResponseEntity<>(responseDto,HttpStatus.OK);
    return ResponseEntity.ok(this.postService.getAllPosts(pageNumber,pageSize,sortBy,sortDir));
}

//@GetMapping("search/{keywords}")
// ResponseEntity<List<PostDto>> searchpost(@PathVariable("keywords")  String keywords) {
//
//     List<PostDto> result = this.postService.searchPost(keywords);
//
//     return new ResponseEntity<List<PostDto>>(result,HttpStatus.OK);
//
//}

}
