package com.example.demo.service.userserviceImpl;

import com.example.demo.entity.Category;
import com.example.demo.entity.Post;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.payloads.PostDto;
import com.example.demo.payloads.ResponseDto;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    PostRepository postRepo;
    @Autowired
    UserRepository  userRepo;
    @Autowired
    CategoryRepository  categoryRepo;
    @Autowired
    ModelMapper modelMapper;
    @Override

    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {
        // Fetch user and category

        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found " + userId));
        Category category = this.categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category Not Found " + categoryId));

        // Map DTO to entity

        Post post = new Post();
        post.setTitle(postDto.getTitle());
        post.setDescription(postDto.getDescription());
        post.setUser(user);
        post.setCategory(category);
        // Save post
        Post savedPost = postRepo.save(post);
        // Convert entity back to DTO

        return modelMapper.map(savedPost, PostDto.class);

    }

//  for update

    @Override
    public PostDto updatepost(PostDto postDto, Integer postId) {
        Post post = this.postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post Not Found " + postId));
       post.setTitle(postDto.getTitle());
       post.setDescription(postDto.getDescription());
       Post savedPost = postRepo.save(post);
       return modelMapper.map(savedPost,PostDto.class);
    }

//     for delete

    @Override
    public void deletePost(Integer postId) {
        Post post = this.postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post Not Found " + postId));
        this.postRepo.delete(post);
    }
//    get post by postId
    @Override
    public PostDto getPostById(Integer postId) {
        Post post = this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post Not Found with Used Id " + postId));
        return modelMapper.map(post,PostDto.class);
   }

// get Post By CategoryId

    @Override
   public List<PostDto> getPostByCategoryId(Integer categoryId){
       Category  cat = this.categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Not Found Post With This CategoryId "+ categoryId));
       List<Post> posts = this.postRepo.findByCategory(cat);
       List<PostDto> postDtos =posts.stream().map(post->modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
   }
//   get Post By UserId
       @Override
    public List<PostDto> getPostByUserId(Integer userId){

        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("Post Not Found with this Used Id " + userId));

       List<Post> posts = this.postRepo.findByUser(user);

       List<PostDto> postDtos= posts.stream().map(post->modelMapper.map(post,PostDto.class)).collect(Collectors.toList());

       return postDtos;

    }


//  pagination implementation
    @Override
    public ResponseDto getAllPosts(Integer pageNumber,Integer pageSize, String sortBy, String Dir) {
        Sort sort =Dir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        PageRequest p = PageRequest.of(pageNumber, pageSize, sort);
        Page<Post> pagePost = this.postRepo.findAll(p);
     List<PostDto> postDtos= pagePost.getContent().stream().map(post->modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
    ResponseDto responseDto = new ResponseDto();

    responseDto.setContent(postDtos);

    responseDto.setTotalPages(pagePost.getTotalPages());

    responseDto.setTotalElements(pagePost.getTotalElements());

    responseDto.setPageNumber(pagePost.getNumber());

    responseDto.setPageSize(pagePost.getSize());

    responseDto.setLastPage(pagePost.isLast());

     return responseDto;

    }

//    @Override
//    public List<PostDto> searchPost(String keyword) {
//        List<Post> posts =
//                postRepo.findByTitleContainingOrDescriptionContaining(
//                        keyword, keyword);
//
//        return posts.stream()
//                .map(post -> modelMapper.map(post, PostDto.class))
//                .toList();
//    }

//  public List<PostDto> searchPost(String keyword){
//    List<Post> posts = this.postRepo.findByTitleContent(keyword,keyword);
//    return posts.stream().map(post -> modelMapper.map(posts,PostDto.class)).toList();
//    }

     @Override
     public ResponseDto searchPosts(
             String keyword, Integer pageNumber, Integer pageSize, String sortBy, String dir) {

         Sort sort = dir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
         PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sort);

         Page<Post> pagePost = postRepo.findByTitleContainingOrDescriptionContaining(keyword, keyword, pageRequest);

         List<PostDto> postDtos = pagePost.getContent().stream()
                 .map(post -> modelMapper.map(post, PostDto.class))
                 .collect(Collectors.toList());

         ResponseDto responseDto = new ResponseDto();
         responseDto.setContent(postDtos);
         responseDto.setTotalPages(pagePost.getTotalPages());
         responseDto.setTotalElements(pagePost.getTotalElements());
         responseDto.setPageNumber(pagePost.getNumber());
         responseDto.setPageSize(pagePost.getSize());
         responseDto.setLastPage(pagePost.isLast());
         return responseDto;

     }

    }
