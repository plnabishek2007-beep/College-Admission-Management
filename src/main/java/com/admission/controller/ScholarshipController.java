package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ScholarshipController {
 private final ScholarshipRepository scholarships; private final ApplicationScholarshipRepository applications; private final ApplicationRepository apps; private final UserRepository users;
 public ScholarshipController(ScholarshipRepository scholarships,ApplicationScholarshipRepository applications,ApplicationRepository apps,UserRepository users){this.scholarships=scholarships;this.applications=applications;this.apps=apps;this.users=users;}
 @GetMapping("/scholarships") public String list(Model model){model.addAttribute("scholarships",scholarships.findAll());return "applicant/scholarships";}
 @PostMapping("/scholarships/{id}/apply")
 public String apply(@PathVariable Long id,@RequestParam Long applicationId){
  ApplicationScholarship a=new ApplicationScholarship();a.setScholarship(scholarships.findById(id).orElseThrow());a.setApplication(apps.findById(applicationId).orElseThrow());applications.save(a);return "redirect:/scholarships";
 }
}
