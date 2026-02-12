package com.example.demo.service.userserviceImpl;

import com.example.demo.entity.Comment;
import com.example.demo.entity.Post;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.payloads.CommentDto;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.service.CommentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl  implements CommentService {
  @Autowired
    private PostRepository postRepo;
  @Autowired
    private CommentRepository commentRepo;
   @Autowired
 private ModelMapper modelMapper;

    @Override
    public CommentDto create(CommentDto commentDto, Integer postId) {
        Post post = this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Not found this post Id " + postId));
        Comment comment = this.modelMapper.map(commentDto,Comment.class);
          comment.setPost(post);
        Comment saveccommt = this.commentRepo.save(comment);

        return this.modelMapper.map(saveccommt,CommentDto.class);
    }

    @Override
    public void deleteComment(Integer commentId) {
        Comment comment= this.commentRepo.findById(commentId) .orElseThrow(()-> new ResourceNotFoundException("Not found this comment Id "+ commentId));

        this.commentRepo.delete(comment);

    }

}
