package com.admission.controller;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.UUID;

@Controller
public class PaymentController {
 private final ApplicationRepository applications;private final PaymentRepository payments;private final UserRepository users;
 public PaymentController(ApplicationRepository applications,PaymentRepository payments,UserRepository users){this.applications=applications;this.payments=payments;this.users=users;}
 @GetMapping("/applications/{id}/payment") public String page(@PathVariable Long id,Model model){
  Application app=applications.findById(id).orElseThrow();model.addAttribute("application",app);model.addAttribute("payments",payments.findByApplication(app));return "applicant/payment";
 }
 @PostMapping("/applications/{id}/payment")
 public String pay(@PathVariable Long id,@RequestParam String outcome,@RequestParam String method){
  Application app=applications.findById(id).orElseThrow();Payment p=new Payment();p.setApplication(app);p.setTransactionId("DEMO-"+UUID.randomUUID().toString().substring(0,12).toUpperCase());
  p.setPaymentType("APPLICATION_FEE");p.setMethod(method);p.setAmount(app.getCourse().getApplicationFee());
  p.setStatus(outcome.equals("success")?PaymentStatus.COMPLETED:outcome.equals("cancel")?PaymentStatus.CANCELLED:PaymentStatus.FAILED);payments.save(p);return "redirect:/applications/"+id+"/payment";
 }
}
