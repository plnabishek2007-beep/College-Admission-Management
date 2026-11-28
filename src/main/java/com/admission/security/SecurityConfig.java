package com.admission.security;

import com.admission.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}

 @Bean UserDetailsService userDetailsService(UserRepository users){
  return email -> users.findByEmail(email).map(u -> org.springframework.security.core.userdetails.User
   .withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).disabled(!u.isEnabled()).build())
   .orElseThrow(() -> new UsernameNotFoundException("User not found"));
 }

 @Bean SecurityFilterChain chain(HttpSecurity http) throws Exception {
  http.authorizeHttpRequests(a -> a.requestMatchers("/","/login","/register","/css/**","/js/**","/images/**","/error","/h2-console/**").permitAll()
   .requestMatchers("/admin/**","/api/admin/**").hasRole("ADMIN")
   .anyRequest().authenticated())
   .formLogin(f -> f.loginPage("/login").defaultSuccessUrl("/dashboard",true).permitAll())
   .logout(l -> l.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll())
   .exceptionHandling(e -> e.accessDeniedPage("/access-denied"))
   .csrf(c -> c.ignoringRequestMatchers("/h2-console/**"))
   .headers(h -> h.frameOptions(f -> f.disable()));
  return http.build();
 }
}
