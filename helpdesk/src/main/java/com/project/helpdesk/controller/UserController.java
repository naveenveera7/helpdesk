package com.project.helpdesk.controller;

import com.project.helpdesk.config.JwtUtil;
import com.project.helpdesk.dto.AuthRequest;
import com.project.helpdesk.dto.AuthResponse;
import com.project.helpdesk.model.User;
import com.project.helpdesk.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private  AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtUtil;


    @PostMapping("/api/auth/register")
    public ResponseEntity<?> register(@RequestBody User u){

        return ResponseEntity.ok(userService.register(u));
    }

    @PostMapping("/api/auth/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        String token = jwtUtil.generateToken(req.email());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }
}
