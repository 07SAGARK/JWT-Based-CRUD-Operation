package com.example.crudOprt.Service;

import com.example.crudOprt.Entity.ApplicationUser;
import com.example.crudOprt.Repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomApplicationUserService implements UserDetailsService {
    @Autowired
    private ApplicationRepository repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        ApplicationUser user=repository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Invalid Credentials"));
        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority(user.getRole())))
                .accountExpired(false)
                .disabled(false)
                .build();

    }
}
