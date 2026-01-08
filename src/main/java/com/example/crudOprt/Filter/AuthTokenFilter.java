package com.example.crudOprt.Filter;

import com.example.crudOprt.JwtUtil.JwtUtil;
import com.example.crudOprt.Service.CustomApplicationUserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private CustomApplicationUserService service;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String jwt=jwtUtil.getJwtFromHeader(request);
            if (jwt!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                String role=jwtUtil.extractRole(jwt);
                List<GrantedAuthority> authorities=List.of(new SimpleGrantedAuthority(role));
                String username=jwtUtil.extractUsername(jwt);
                UserDetails userDetails=service.loadUserByUsername(username);
                if (jwtUtil.validateToken(jwt)){
                    UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(
                            userDetails.getUsername(),
                            null,
                            authorities
                    );
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        }catch (Exception e){
            System.out.println(e);
        }
        filterChain.doFilter(request, response);
    }
}
