package com.admission.controller;

import com.admission.entity.Course;
import com.admission.repository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller @RequestMapping("/admin/courses")
public class CourseController {
 private final CourseRepository courses;
 public CourseController(CourseRepository courses){this.courses=courses;}
 @GetMapping public String list(Model model){model.addAttribute("courses",courses.findAll());model.addAttribute("course",new Course());return "admin/courses";}
 @PostMapping public String save(Course course){courses.save(course);return "redirect:/admin/courses";}
 @PostMapping("/{id}/toggle") public String toggle(@PathVariable Long id){Course c=courses.findById(id).orElseThrow();c.setActive(!c.isActive());courses.save(c);return "redirect:/admin/courses";}
 @PostMapping("/{id}/delete") public String delete(@PathVariable Long id){courses.deleteById(id);return "redirect:/admin/courses";}
}
