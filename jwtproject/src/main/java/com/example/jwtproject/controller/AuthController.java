package com.example.jwtproject.controller;

import com.example.jwtproject.entity.User;
import com.example.jwtproject.repository.UserRepository;
import com.example.jwtproject.service.UserService;
import com.example.jwtproject.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    UserService userService;

    @Autowired
    UserRepository userRepository;
    @Autowired
     PasswordEncoder passwordEncoder;

   @Autowired
    JwtUtil jwtUtil;
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String,String> body){
        String email=body.get("email");
        String password = passwordEncoder.encode(body.get("password"));

        if(userRepository.findByEmail(email).isPresent()){
          return new ResponseEntity<>("Email already exist..!!", HttpStatus.CONFLICT);
        }
        User user = new User();   // create new user
        user.setEmail(email);
        user.setPassword(password);
      userService.createUser(user);
        return new ResponseEntity<>("Successfully created..!!", HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String,String> body){
        String email=body.get("email");
        String password = body.get("password");

        var userOptional=userRepository.findByEmail(email);
        if(userOptional.isEmpty()){
            return new ResponseEntity<>("User not Registered..!!", HttpStatus.UNAUTHORIZED);
        }
     User user=userOptional.get();
      if(!passwordEncoder.matches(password,user.getPassword())) {
          return new ResponseEntity<>("Incorrect password..!!", HttpStatus.UNAUTHORIZED);
      }
        String token=jwtUtil.generateToken(email);

        return ResponseEntity.ok(Map.of("Token",token));
    }

}
