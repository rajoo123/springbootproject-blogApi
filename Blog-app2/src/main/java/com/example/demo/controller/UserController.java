package com.example.demo.controller;

import com.example.demo.payloads.UserDto;
import com.example.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/users")
public class UserController {
   private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserDto> createuser(@RequestBody UserDto userDto){
       UserDto saveUser = userService.createuser(userDto);
       return new ResponseEntity<>(saveUser, HttpStatus.CREATED);

    }

//    get user by user id
   @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getuser(@PathVariable Integer id){
        UserDto userDto = userService.getUserById(id);
        return new ResponseEntity<>(userDto,HttpStatus.OK);
 }

    @GetMapping("/Alluser")
    public ResponseEntity<List<UserDto>> getAllUsers()
    {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("update/{id}")
  public ResponseEntity<UserDto> updateuser(@PathVariable Integer id, @RequestBody UserDto userDto){
  UserDto updateuser = userService.updateuser(userDto,id);
  return new ResponseEntity<>(updateuser,HttpStatus.OK);

 }
 @PreAuthorize("hasRole('ADMIN')")
 @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteuser(@PathVariable Integer id){
        this.userService.deleteUserById(id);
        return  ResponseEntity.ok("User Deleted With Id "+id);
 }
}
