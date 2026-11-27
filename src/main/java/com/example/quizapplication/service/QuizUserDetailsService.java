
package com.example.quizapplication.service;

import com.example.quizapplication.model.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class QuizUserDetailsService implements UserDetailsService {

    // Store users in memory
    private final Map<String, User> users = new HashMap<>();

    // Password encoder for securely storing passwords
    private final PasswordEncoder passwordEncoder =
            PasswordEncoderFactories.createDelegatingPasswordEncoder();

    // Load user details using username
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = users.get(username);

        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(new SimpleGrantedAuthority(user.getRole()))
                .build();
    }

    // Register a new user
    public void registerUser(String username, String password,
                             String email, String role) {

        if (users.containsKey(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        String encodedPassword = passwordEncoder.encode(password);

        User newUser = new User(username, email, encodedPassword, role);

        users.put(username, newUser);
    }
    // Create a default administrator account
    public QuizUserDetailsService() {
        registerUser(
                "admin",
                "admin123",
                "admin@example.com",
                "ROLE_ADMIN"
        );
    }
}
