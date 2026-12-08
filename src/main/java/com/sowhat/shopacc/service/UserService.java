package com.sowhat.shopacc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.repository.UserRepository;

@Service 
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public  List<User> getAllUsers(){
        return this.userRepository.findAll();
    }

    public User getUserById(Long id){
        return this.userRepository.findById(id).orElse(null);
    }

    public User createUser(User user){
        return this.userRepository.save(user);
    }
}
