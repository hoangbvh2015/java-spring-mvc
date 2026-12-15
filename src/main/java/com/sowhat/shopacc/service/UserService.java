package com.sowhat.shopacc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sowhat.shopacc.domain.Role;
import com.sowhat.shopacc.domain.User;
import com.sowhat.shopacc.repository.RoleRepository;
import com.sowhat.shopacc.repository.UserRepository;

@Service 
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;


    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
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

    public void deleteUser(User user){
        this.userRepository.delete(user);
    }

    public Role getRoleByName(String roleName){
        return this.roleRepository.findByName(roleName);
    }

    public User getUserByUsername(String email) {
        return this.userRepository.findByEmail(email);
    }
}
