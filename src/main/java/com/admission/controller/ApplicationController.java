package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.Year;

@Controller
public class ApplicationController {
 private final ApplicationRepository applications; private final CourseRepository courses; private final UserRepository users;
 public ApplicationController(ApplicationRepository applications,CourseRepository courses,UserRepository users){this.applications=applications;this.courses=courses;this.users=users;}

 @GetMapping("/applications")
 public String applicantApplications(@AuthenticationPrincipal UserDetails principal,Model model){
  User u=users.findByEmail(principal.getUsername()).orElseThrow();
  model.addAttribute("applications",applications.findByApplicant(u)); model.addAttribute("courses",courses.findByActiveTrue());
  return "applicant/applications";
 }
 @GetMapping("/applications/new")
 public String form(Model model){model.addAttribute("application",new Application());model.addAttribute("courses",courses.findByActiveTrue());return "applicant/application-form";}
 @PostMapping("/applications")
 public String save(@AuthenticationPrincipal UserDetails principal,@ModelAttribute("application") Application application,@RequestParam Long courseId,@RequestParam(defaultValue="false") boolean submit){
  User u=users.findByEmail(principal.getUsername()).orElseThrow();
  application.setApplicant(u); application.setCourse(courses.findById(courseId).orElseThrow());
  if(application.getPercentage()!=null) application.setEligible(application.getPercentage()>=application.getCourse().getMinimumPercentage());
  if(application.getApplicationNumber()==null){long seq=applications.count()+1;application.setApplicationNumber("ADM-"+Year.now().getValue()+"-"+String.format("%06d",seq));}
  application.setStatus(submit?ApplicationStatus.SUBMITTED:ApplicationStatus.DRAFT);applications.save(application);
  return "redirect:/applications";
 }
 @GetMapping("/admin/applications")
 public String adminList(Model model,@RequestParam(required=false) Long courseId,@RequestParam(required=false) ApplicationStatus status){
  model.addAttribute("applications",applications.findAll());model.addAttribute("courses",courses.findAll());model.addAttribute("statuses",ApplicationStatus.values());
  return "admin/applications";
 }
 @PostMapping("/admin/applications/{id}/status")
 public String status(@PathVariable Long id,@RequestParam ApplicationStatus status,@RequestParam(required=false) String note){
  Application app=applications.findById(id).orElseThrow();app.setStatus(status);app.setAdminNotes(note);applications.save(app);return "redirect:/admin/applications";
 }
}
