package com.example.carsdetails.Service;


import com.example.carsdetails.Model.User;
import com.example.carsdetails.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    @Autowired
    UserRepository userRepository;


    public String register(User user) {
        userRepository.save(user);
        return "Register successful";
    }
}





