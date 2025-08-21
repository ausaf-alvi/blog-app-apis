package com.codewithausaf.blog.services.impl;

import com.codewithausaf.blog.entities.User;
import com.codewithausaf.blog.exceptions.ResourceNotFoundException;
import com.codewithausaf.blog.payloads.UserDto;
import com.codewithausaf.blog.repositories.UserRepo;
import com.codewithausaf.blog.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDto createUser(UserDto userDto) {
        // Implementation for creating a user
//        this.userRepo.save();
        System.out.println("User Service Implementation, User: "+userDto.getName());
        User user=this.dtoToEntity(userDto);
        User savedUser=this.userRepo.save(user);
        return this.entityToDto(savedUser);
    }

    @Override
    public UserDto updateUser(UserDto userDto, Integer userId) {
        // Implementation for updating a user
        User user=this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "user Id", userId));
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());
        this.userRepo.save(user);
        UserDto userDto1=this.entityToDto(user);
        return userDto1;
    }

    @Override
    public UserDto getUserById(Integer userId) {
        // Implementation for getting a user by ID
        User user=this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User", "user Id", userId));
        UserDto userDto=this.entityToDto(user);
        return userDto;
    }

    @Override
    public List<UserDto> getAllUsers() {
        // Implementation for getting all users
        List<User> users = this.userRepo.findAll();
        List<UserDto> userDtos=users.stream().map(user -> this.entityToDto(user)).collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public void deleteUser(Integer userId) {
        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "user Id", userId));
        this.userRepo.delete(user);
        // Implementation for deleting a user
    }

    private User dtoToEntity(UserDto userDto) {
        User user=this.modelMapper.map(userDto, User.class);
        return user;
//        User user = new User();
//        user.setId(userDto.getId());
//        user.setName(userDto.getName());
//        user.setEmail(userDto.getEmail());
//        user.setPassword(userDto.getPassword());
//        user.setAbout(userDto.getAbout());
//        return user;
    }
    private UserDto entityToDto(User user) {
        UserDto userDto=this.modelMapper.map(user,UserDto.class);
//        UserDto userDto = new UserDto();
//        userDto.setId(user.getId());
//        userDto.setName(user.getName());
//        userDto.setEmail(user.getEmail());
//        userDto.setPassword(user.getPassword());
//        userDto.setAbout(user.getAbout());
        return userDto;
    }
}
