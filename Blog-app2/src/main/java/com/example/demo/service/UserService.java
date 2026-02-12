package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.payloads.UserDto;

import java.util.List;
import java.util.stream.Stream;

public interface UserService {

    public UserDto createuser(UserDto userDto);

    public UserDto getUserById(Integer id);

//    public Stream<UserDto> getAllUsers();

    List<UserDto> getAllUsers();

    public UserDto  updateuser (UserDto userDto, Integer id);


    public void deleteUserById(Integer id);

    User registerUser(User user);

}
