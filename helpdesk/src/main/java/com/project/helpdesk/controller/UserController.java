package com.project.helpdesk.controller;

import com.project.helpdesk.config.JwtUtil;
import com.project.helpdesk.dto.AuthRequest;
import com.project.helpdesk.dto.AuthResponse;
import com.project.helpdesk.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private  AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtUtil;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody java.util.Map<String, String> body){
        var user = userService.register(body.get("name"), body.get("email"), body.get("password"));
        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        String token = jwtUtil.generateToken(req.email());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
