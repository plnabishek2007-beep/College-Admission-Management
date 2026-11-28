package com.admission.controller;

import com.admission.entity.Application;
import com.admission.entity.Course;
import com.admission.repository.ApplicationRepository;
import com.admission.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api")
public class ApiController {
 private final CourseRepository courses; private final ApplicationRepository applications;
 public ApiController(CourseRepository courses,ApplicationRepository applications){this.courses=courses;this.applications=applications;}
 @GetMapping("/courses") public List<Course> courses(){return courses.findAll();}
 @GetMapping("/applications") public List<Application> applications(){return applications.findAll();}
 @GetMapping("/applications/{id}") public Application application(@PathVariable Long id){return applications.findById(id).orElseThrow();}
}
