package com.example.carsdetails.Controller;


import com.example.carsdetails.Model.User;
import com.example.carsdetails.Model.vehicle;
import com.example.carsdetails.Repository.UserRepository;
import com.example.carsdetails.Security.JwtUtil;
import com.example.carsdetails.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserService userService;

    @Autowired
    JwtUtil jwtUtil;

@PostMapping("/register")
    public String register(@RequestBody Map<String,String> user)
{
    String email=user.get("email");
    String password=user.get("password");
    password=passwordEncoder.encode(password);

    if(userRepository.findById(email).isPresent())
    {
        return "Email Already Exists";
    }

    userService.register(User.builder().email(email).password(password).build());
    return "Register Success";
}


@PostMapping("/login")
    public String login(@RequestBody Map<String,String> user)
{
    String email=user.get("email");
    String password=user.get("password");

    User data=userRepository.findById(email).orElse(null);

    if(data==null)
    {
        return "Email Does Not Exists";
    }

    if(passwordEncoder.matches(password,data.getPassword()))
    {
        String token=jwtUtil.generateToken(email);
        return token;
    }
    else {
        return "Wrong Password";
    }
}

}
