package com.admission.controller;

import com.admission.entity.User;
import com.admission.repository.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
 private final UserRepository users; private final ApplicationRepository applications; private final CourseRepository courses;
 private final PaymentRepository payments; private final NotificationRepository notifications;
 public DashboardController(UserRepository users,ApplicationRepository applications,CourseRepository courses,PaymentRepository payments,NotificationRepository notifications){this.users=users;this.applications=applications;this.courses=courses;this.payments=payments;this.notifications=notifications;}
 @GetMapping("/dashboard")
 public String dashboard(@AuthenticationPrincipal UserDetails principal,Model model){
  User u=users.findByEmail(principal.getUsername()).orElseThrow();
  if(u.getRole().name().equals("ADMIN")){
   model.addAttribute("totalApplications",applications.count()); model.addAttribute("totalCourses",courses.count());
   model.addAttribute("recent",applications.findAll().stream().limit(8).toList()); model.addAttribute("applications",applications.findAll());
   return "admin/dashboard";
  }
  model.addAttribute("user",u); model.addAttribute("applications",applications.findByApplicant(u));
  model.addAttribute("notifications",notifications.findByRecipientOrderByCreatedAtDesc(u));
  return "applicant/dashboard";
 }
}
