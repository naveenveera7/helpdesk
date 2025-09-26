package com.project.helpdesk.service;

import com.project.helpdesk.model.User;
import com.project.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(User user) {
        User u = new User();
        u.setName(user.getName());
        u.setEmail(user.getEmail());
        u.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
        u.setRole(com.project.helpdesk.model.Role.CUSTOMER);
        return userRepository.save(u);
    }

    public Optional<User> findByEmail(String email) { return userRepository.findByEmail(email); }
    public User getUserById(Long id) { return userRepository.findById(id).orElse(null); }

}
