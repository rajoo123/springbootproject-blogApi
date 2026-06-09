package com.example.demo.service.userserviceImpl;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.payloads.UserDto;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.*;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private PasswordEncoder passwordEncoder;
  private final   UserRepository userRepo;
    @Autowired
  private ModelMapper modelMapper;
    @Autowired
  private RoleRepository rolerepo;
  public UserServiceImpl(UserRepository userRepo) {
    this.userRepo = userRepo;
  }

//   role code

    public  User registerUser(User user){
      // Default Role
        user.setPassword(passwordEncoder.encode(user.getPassword()));
      Role userRole = this.rolerepo.findByName("ROLE_ADMIN");

//      Role Assign

        user.getRoles().add(userRole);

//        save user

        return userRepo.save(user);

    }


    @Override
    public UserDto createuser(UserDto userDto){

        User user1 = this.modelMapper.map(userDto,User.class);

//        i was convert manully  below

//        user1.setName(userDto.getName());
//        user1.setPassword(userDto.getPassword());
//        user1.setEmail(userDto.getEmail());
//        user1.setAbout(userDto.getAbout());

        User savedUser = userRepo.save(user1);

        UserDto savedUserDto = this.modelMapper.map(savedUser, UserDto.class);

//        i was convert manully  below

//        savedUserDto.setName(savedUser.getName());
//        savedUserDto.setPassword(savedUser.getPassword());
//        savedUserDto.setEmail(savedUser.getEmail());
//        savedUserDto.setAbout(savedUser.getAbout());
        return savedUserDto;
    }

//    get user by user id
    public UserDto getUserById(Integer id){
      User user = this.userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("user not found with id "+id ));
//      UserDto userDto = this.modelMapper.map(user,UserDto.class);
        UserDto userDto = new UserDto();
       userDto.setName(user.getName());
//      userDto.setPassword(user.getPassword());
      userDto.setEmail(user.getEmail());
      userDto.setAbout(user.getAbout());
      return userDto;
    }

    @Override
    public List <UserDto> getAllUsers() {
      List<User> users = this.userRepo.findAll();

      return users.stream().map(user-> {
          UserDto userDto = new UserDto();
          userDto.setName(user.getName());
          userDto.setEmail(user.getEmail());
          userDto.setAbout(user.getAbout());
          return userDto;
      }).collect(Collectors.toList());

    }

    @Override
      public UserDto updateuser(UserDto userDto, Integer id) {
      User user = this.userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("user not found with id "+id));
      user.setName(userDto.getName());
      user.setEmail(userDto.getEmail());
      user.setAbout(userDto.getAbout());
      User saveduser = this.userRepo.save(user);

      return modelMapper.map(saveduser, UserDto.class);

    }
 public void deleteUserById(Integer id){
      User user = this.userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("user not found with id "+id));
     this.userRepo.delete(user);

 }

}
