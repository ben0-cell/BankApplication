package com.example.BankApplication.service;

import com.example.BankApplication.model.User;
import com.example.BankApplication.model.UserPrincipal;
import com.example.BankApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user1 = userRepository.findByEmail(email);
        if (user1 == null) {
            throw new UsernameNotFoundException(email);
        }
        return new UserPrincipal(user1);
    }
}
