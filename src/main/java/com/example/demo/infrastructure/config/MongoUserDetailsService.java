package com.example.demo.infrastructure.config;

import com.example.demo.infrastructure.adapter.out.persistence.mongo.AppUserDocument;
import com.example.demo.infrastructure.adapter.out.persistence.mongo.MongoAppUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class MongoUserDetailsService implements UserDetailsService {

    private final MongoAppUserRepository userRepository;

    public MongoUserDetailsService(MongoAppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUserDocument user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Set<String> roles = user.getRoles() == null || user.getRoles().isEmpty()
                ? Set.of("USER")
                : user.getRoles();

        return User.withUsername(user.getUsername())
                .password(user.getPasswordHash())
            .roles(roles.toArray(String[]::new))
                .build();
    }
}
