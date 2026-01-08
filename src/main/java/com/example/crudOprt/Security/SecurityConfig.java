package com.example.crudOprt.Security;

import com.example.crudOprt.Filter.AuthTokenFilter;
import com.example.crudOprt.Service.CustomApplicationUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Autowired
    private AuthTokenFilter authTokenFilter;
    @Autowired
    private CustomApplicationUserService service;

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
        provider.setUserDetailsService(service);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)throws Exception{
        return configuration.getAuthenticationManager();
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)throws Exception{
        http
        .csrf(csrf->csrf.disable())
                .headers(header->header.frameOptions(frame->frame.sameOrigin()))
                .authorizeHttpRequests(auth->
                        auth.requestMatchers("/auth/**","/h2-console/**").permitAll()
                                .requestMatchers(HttpMethod.POST,"/product/add").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT,"/product/**").hasRole("ADMIN")
                                .requestMatchers("/product/get").hasRole("USER")
                                .requestMatchers(HttpMethod.DELETE,"/product/**").hasRole("USER")
                                .requestMatchers("/product/vendor").hasAnyRole("USER","ADMIN")
                                .anyRequest().authenticated())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.authenticationProvider(authenticationProvider());
        http.addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
