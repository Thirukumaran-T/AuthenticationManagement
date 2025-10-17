package com.example.Authentication.Controller;

import com.example.Authentication.Entities.User;
import com.example.Authentication.Repositories.UserRepository;
import com.example.Authentication.Service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/signup")
    public Map<String,String> signup(@RequestBody User request){
        if(userRepository.existsByEmail(request.email)){
            throw new RuntimeException("Email already registered");
        }
        User user = new User();
        user.name = request.name;
        user.email = request.email;
        user.password = passwordEncoder.encode(request.password);
        userRepository.save(user);
        String token = jwtService.generateToken(user.email);
        return Map.of("token", token);
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody User request){
        User user = userRepository.findByEmail(request.email)
                .orElseThrow(()->new RuntimeException("User not found"));
        if(!passwordEncoder.matches(request.password, user.password)){
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtService.generateToken(user.email);
        return Map.of("token", token);
    }
}
