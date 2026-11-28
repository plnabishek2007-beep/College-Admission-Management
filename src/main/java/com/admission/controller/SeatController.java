package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@Controller
public class SeatController {
 private final SeatAllocationRepository allocations;private final CourseRepository courses;private final ApplicationRepository applications;private final AdmissionLetterRepository letters;
 public SeatController(SeatAllocationRepository allocations,CourseRepository courses,ApplicationRepository applications,AdmissionLetterRepository letters){this.allocations=allocations;this.courses=courses;this.applications=applications;this.letters=letters;}
 @PostMapping("/admin/applications/{id}/allocate")
 @Transactional
 public String allocate(@PathVariable Long id){
  Application app=applications.findById(id).orElseThrow();
  if(!Boolean.TRUE.equals(app.getEligible())||app.getStatus()==ApplicationStatus.REJECTED)return "redirect:/admin/applications";
  Course c=courses.findById(app.getCourse().getId()).orElseThrow();
  if(c.getAvailableSeats()>0&&!allocations.findByApplication(app).isPresent()){
   SeatAllocation a=new SeatAllocation();a.setApplication(app);a.setCourse(c);allocations.save(a);
   c.setAvailableSeats(c.getAvailableSeats()-1);courses.save(c);app.setStatus(ApplicationStatus.ACCEPTED);applications.save(app);
   AdmissionLetter l=new AdmissionLetter();l.setApplication(app);l.setLetterNumber("AH-"+java.time.Year.now().getValue()+"-"+String.format("%06d",app.getId()));letters.save(l);
  }
  return "redirect:/admin/applications";
 }
}
