package com.example.crudOprt.Controller;

import com.example.crudOprt.Entity.ApplicationUser;
import com.example.crudOprt.JwtUtil.JwtUtil;
import com.example.crudOprt.Repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private ApplicationRepository repository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody ApplicationUser user){
        if (repository.findByUsername(user.getUsername()).isPresent()){
            return ResponseEntity.badRequest().build();
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_"+user.getRole());
        repository.save(user);

        return ResponseEntity.ok().build();
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword()));
            ApplicationUser user=repository.findByUsername(request.getUsername()).orElseThrow(()->new UsernameNotFoundException("Invalid Credentials"));
            String jwt=jwtUtil.generateToken(user.getUsername(),user.getRole());
            return ResponseEntity.ok(new LoginResponse(jwt));
        }
        catch (BadCredentialsException e){
            return ResponseEntity.badRequest().build();
        }

    }
}
