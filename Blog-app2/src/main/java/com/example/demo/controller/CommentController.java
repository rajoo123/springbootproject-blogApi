package com.example.demo.controller;

import com.example.demo.payloads.CommentDto;
import com.example.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
public class CommentController

{
 @Autowired

    private CommentService commentService;

    @PostMapping("post/{postId}/comment")

   ResponseEntity<CommentDto> createcoment(@RequestBody CommentDto commentDto , @PathVariable Integer postId){

        CommentDto createcomment = this.commentService.create(commentDto,postId);

        return new ResponseEntity<CommentDto>(createcomment, HttpStatus.CREATED);

    }
    @DeleteMapping("deletecomment/{commentId}")

    ResponseEntity<String> deletecomment(@PathVariable Integer commentId){

          this.commentService.deleteComment(commentId);

          return new  ResponseEntity <>("Comment deleted Successfully",HttpStatus.OK);

    }

}
