package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
public class MeritController {
 private final MeritRepository merit; private final ApplicationRepository applications; private final CourseRepository courses;
 public MeritController(MeritRepository merit,ApplicationRepository applications,CourseRepository courses){this.merit=merit;this.applications=applications;this.courses=courses;}
 @GetMapping("/admin/merit")
 public String page(@RequestParam(required=false) Long courseId,Model model){
  model.addAttribute("courses",courses.findAll()); model.addAttribute("entries",courseId==null?List.of():merit.findByCourseIdOrderByRankPositionAsc(courseId));return "admin/merit";
 }
 @PostMapping("/admin/merit/generate")
 @Transactional
 public String generate(@RequestParam Long courseId){
  merit.deleteByCourseId(courseId);Course course=courses.findById(courseId).orElseThrow();
 merit.flush();
  List<MeritListEntry> entries=new ArrayList<>();
  for(Application app:applications.findByCourseId(courseId)){
   if(app.getStatus()==ApplicationStatus.REJECTED||Boolean.FALSE.equals(app.getEligible()))continue;
   double academic=Math.round((app.getPercentage()==null?0:app.getPercentage())*.60*100)/100d;
   double entrance=Math.round((app.getEntranceScore()==null?0:app.getEntranceScore())*.30*100)/100d;
   double additional=0d; double total=Math.round((academic+entrance+additional)*100)/100d;
   MeritListEntry e=new MeritListEntry();e.setApplication(app);e.setCourse(course);e.setAcademicScore(academic);e.setEntranceScore(entrance);e.setAdditionalScore(additional);e.setTotalScore(total);entries.add(e);
  }
  entries.sort(Comparator.comparing(MeritListEntry::getTotalScore).reversed()
   .thenComparing(e->e.getApplication().getPercentage(),Comparator.nullsLast(Comparator.reverseOrder()))
   .thenComparing(e->e.getApplication().getApplicationNumber()));
  int rank=1;for(MeritListEntry e:entries){e.setRankPosition(rank++);merit.save(e);}
  return "redirect:/admin/merit?courseId="+courseId;
 }
}
