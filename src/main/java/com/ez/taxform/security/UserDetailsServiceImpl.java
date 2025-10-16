package com.ez.taxform.security;

import com.ez.taxform.model.User;
import com.ez.taxform.repo.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repo;

    public UserDetailsServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = repo.findByUserName(username)
                .orElseGet(() -> repo.findByEmail(username)
                        .orElseThrow(() -> new UsernameNotFoundException("User not found")));

        String loginName = (u.getUserName() != null && !u.getUserName().isBlank())
                ? u.getUserName()
                : u.getEmail();

        return org.springframework.security.core.userdetails.User
                .withUsername(loginName)
                .password(u.getPassword())
                .authorities("USER")
                .build();
    }
}
