package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.UUID;

@Controller
public class DocumentController {
 private final ApplicationRepository applications;private final DocumentRepository documents;private final UserRepository users;
 @Value("${admit.upload-dir}") private String uploadDir;
 public DocumentController(ApplicationRepository applications,DocumentRepository documents,UserRepository users){this.applications=applications;this.documents=documents;this.users=users;}
 @GetMapping("/applications/{id}/documents") public String list(@PathVariable Long id,Model model){
  Application app=applications.findById(id).orElseThrow();model.addAttribute("application",app);model.addAttribute("documents",documents.findByApplication(app));return "applicant/documents";
 }
 @PostMapping("/applications/{id}/documents")
 public String upload(@PathVariable Long id,@RequestParam String documentType,@RequestParam("file")MultipartFile file,Model model)throws Exception{
  Application app=applications.findById(id).orElseThrow();
  String c=file.getContentType();if(c==null||!(c.equals("application/pdf")||c.equals("image/jpeg")||c.equals("image/png"))){model.addAttribute("error","Only PDF, JPG, JPEG and PNG files are allowed.");model.addAttribute("application",app);model.addAttribute("documents",documents.findByApplication(app));return "applicant/documents";}
  if(file.getSize()>5*1024*1024){model.addAttribute("error","File exceeds the 5 MB limit.");model.addAttribute("application",app);model.addAttribute("documents",documents.findByApplication(app));return "applicant/documents";}
  Path dir=Paths.get(uploadDir).toAbsolutePath().normalize();Files.createDirectories(dir);
  String ext=Paths.get(file.getOriginalFilename()).getFileName().toString();int dot=ext.lastIndexOf('.');ext=dot>=0?ext.substring(dot):".bin";
  String safe=UUID.randomUUID()+ext.toLowerCase();Files.copy(file.getInputStream(),dir.resolve(safe),StandardCopyOption.REPLACE_EXISTING);
  Document d=new Document();d.setApplication(app);d.setDocumentType(documentType);d.setOriginalName(file.getOriginalFilename());d.setStoredName(safe);d.setContentType(c);d.setSizeBytes(file.getSize());d.setStatus(DocumentStatus.PENDING);documents.save(d);
  app.setStatus(ApplicationStatus.DOCUMENTS_PENDING);applications.save(app);return "redirect:/applications/"+id+"/documents";
 }
 @GetMapping("/admin/documents/{id}")
 public ResponseEntity<Resource> download(@PathVariable Long id){
  Document d=documents.findById(id).orElseThrow();Path p=Paths.get(uploadDir).toAbsolutePath().normalize().resolve(d.getStoredName()).normalize();
  if(!p.startsWith(Paths.get(uploadDir).toAbsolutePath().normalize())||!Files.exists(p))return ResponseEntity.notFound().build();
  try{Resource r=new UrlResource(p.toUri());return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"inline; filename=\""+d.getOriginalName()+"\"").contentType(MediaType.parseMediaType(d.getContentType())).body(r);}catch(Exception e){return ResponseEntity.notFound().build();}
 }
 @PostMapping("/admin/documents/{id}/verify")
 public String verify(@PathVariable Long id,@RequestParam DocumentStatus status,@RequestParam(required=false) String remarks,@AuthenticationPrincipal UserDetails principal){
  Document d=documents.findById(id).orElseThrow();d.setStatus(status);d.setRemarks(remarks);d.setVerifiedAt(java.time.Instant.now());d.setVerifiedBy(users.findByEmail(principal.getUsername()).orElseThrow());documents.save(d);return "redirect:/admin/applications";
 }
}
