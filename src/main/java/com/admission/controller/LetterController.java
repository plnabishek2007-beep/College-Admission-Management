package com.admission.controller;

import com.admission.entity.Application;
import com.admission.entity.ApplicationStatus;
import com.admission.entity.AdmissionLetter;
import com.admission.repository.AdmissionLetterRepository;
import com.admission.repository.ApplicationRepository;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.nio.charset.StandardCharsets;

@Controller
public class LetterController {
 private final ApplicationRepository applications;private final AdmissionLetterRepository letters;
 public LetterController(ApplicationRepository applications,AdmissionLetterRepository letters){this.applications=applications;this.letters=letters;}
 @GetMapping("/applications/{id}/letter")
 public ResponseEntity<byte[]> letter(@PathVariable Long id){
  Application app=applications.findById(id).orElseThrow();
  if(app.getStatus()!=ApplicationStatus.ACCEPTED)return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
  AdmissionLetter letter=letters.findByApplication(app).orElseThrow();
  String html="<html><body><h1>ADMIT HUB</h1><h2>Admission Letter</h2><p>Letter: "+letter.getLetterNumber()+"</p><p>Applicant: "+app.getFullName()+"</p><p>Application: "+app.getApplicationNumber()+"</p><p>Course: "+app.getCourse().getName()+"</p><p>Status: ACCEPTED</p><p>Please confirm enrollment and complete the tuition fee process.</p></body></html>";
  return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=admission-letter-"+app.getApplicationNumber()+".html").contentType(MediaType.TEXT_HTML).body(html.getBytes(StandardCharsets.UTF_8));
 }
}
