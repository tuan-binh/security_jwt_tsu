package com.example.demo_security_jwt.controllers;

import com.example.demo_security_jwt.dto.resp.JwtRes;
import com.example.demo_security_jwt.models.User;
import com.example.demo_security_jwt.repositories.IUserRepository;
import com.example.demo_security_jwt.security.jwt.JwtService;
import com.example.demo_security_jwt.security.principal.MyUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager manager;
    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user)  {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return new ResponseEntity<>("Register successfully", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        // đăng nhập thông quan đôi tượng authentication manager và bên trong là UsernamePasswordAuthenticationToken
        Authentication authentication = manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );
        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails.getUsername());
        JwtRes jwtRes = JwtRes.builder()
                .token(token)
                .user(user)
                .build();
        return new ResponseEntity<>(jwtRes, HttpStatus.OK);
    }

}
