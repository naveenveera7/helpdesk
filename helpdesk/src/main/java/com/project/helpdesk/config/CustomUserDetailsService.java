package com.project.helpdesk.config;

import com.project.helpdesk.repository.AgentRepository;
import com.project.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final AgentRepository agentRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).map(u->new User(u.getEmail(),u.getPasswordHash(),List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole().name()))))
                .orElseGet(()-> agentRepository.findByEmail(username).map(a->new User(a.getEmail(),a.getPasswordHash(),List.of(new SimpleGrantedAuthority("ROLE_"+a.getRole().name())))).orElseThrow(()->new UsernameNotFoundException("User Not found")) );
    }
}