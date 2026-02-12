package com.example.demo.service;

import com.example.demo.payloads.CommentDto;

public interface CommentService {

    CommentDto create(CommentDto commentDto , Integer postId);

    void deleteComment(Integer commentId);
}
