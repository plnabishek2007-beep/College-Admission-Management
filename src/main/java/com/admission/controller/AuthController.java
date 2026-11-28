package com.admission.controller;

import com.admission.entity.Role;
import com.admission.entity.User;
import com.admission.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthController(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
 @GetMapping("/") public String home(){return "index";}
 @GetMapping("/login") public String login(){return "auth/login";}
 @GetMapping("/register") public String register(){return "auth/register";}
 @PostMapping("/register") public String register(@RequestParam String fullName,@RequestParam String email,@RequestParam String password,@RequestParam String confirmPassword,Model model){
  if(!password.equals(confirmPassword)){model.addAttribute("error","Passwords do not match.");return "auth/register";}
  if(users.existsByEmail(email)){model.addAttribute("error","Email is already registered.");return "auth/register";}
  if(password.length()<8){model.addAttribute("error","Password must contain at least 8 characters.");return "auth/register";}
  User u=new User();u.setFullName(fullName);u.setEmail(email.trim().toLowerCase());u.setPassword(encoder.encode(password));u.setRole(Role.APPLICANT);users.save(u);
  return "redirect:/login?registered";
 }
 @GetMapping("/access-denied") public String denied(){return "error/access-denied";}
}
