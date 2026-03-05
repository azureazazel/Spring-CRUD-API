package com.example.crud.service;
import com.example.crud.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.crud.entity.User;

@Service
@RequiredArgsConstructor


public class UserService {
    private final UserRepository userRepo;
    public User create(User user){
        if(userRepo.findByEmail(user.getEmail()).isPresent()){
            throw new IllegalArgumentException("User already exists");
        } 
        return userRepo.save(user);
    }
    public List<User> getAll(){
        return userRepo.findAll();
    }
    
    public void delete(Long id){
        userRepo.deleteById(id);
    }

    public User update(Long id, User user){

        User existingUser = userRepo.findUserById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());

        return userRepo.save(existingUser); 
    }
}
