package com.admission.controller;

import com.admission.entity.User;
import com.admission.repository.NotificationRepository;
import com.admission.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class NotificationController {
 private final NotificationRepository notifications;private final UserRepository users;
 public NotificationController(NotificationRepository notifications,UserRepository users){this.notifications=notifications;this.users=users;}
 @GetMapping("/notifications") public String list(@AuthenticationPrincipal UserDetails principal,Model model){
  User u=users.findByEmail(principal.getUsername()).orElseThrow();model.addAttribute("notifications",notifications.findByRecipientOrderByCreatedAtDesc(u));return "applicant/notifications";
 }
 @PostMapping("/notifications/{id}/read") public String read(@PathVariable Long id){var n=notifications.findById(id).orElseThrow();n.setReadFlag(true);notifications.save(n);return "redirect:/notifications";}
}
