package com.example.Firstproject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Firstproject.Repository.UserRepository;
import com.example.Firstproject.entity.User;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public String registerUser(User user) {
        userRepo.save(user);
        return "User Registered Successfully";
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public String deleteUser(Long id) {
        userRepo.deleteById(id);
        return "User Deleted Successfully";
    }
    public String updateUser(User user) {
        userRepo.save(user);
        return "User Updated Successfully";
    }
}