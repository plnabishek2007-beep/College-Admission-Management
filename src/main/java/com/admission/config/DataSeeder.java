package com.admission.config;

import com.admission.entity.*;
import com.admission.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(UserRepository users, CourseRepository courses, ApplicationRepository apps,
  PaymentRepository payments, ScholarshipRepository scholarships, NotificationRepository notifications,
  PasswordEncoder encoder){
  return args -> {
   if(users.count()>0) return;
   User admin=new User(); admin.setFullName("Demo Administrator"); admin.setEmail("admin@admit-hub.local"); admin.setPassword(encoder.encode("Admin@123")); admin.setRole(Role.ADMIN); users.save(admin);
   User applicant=new User(); applicant.setFullName("Arjun Kumar"); applicant.setEmail("applicant@admit-hub.local"); applicant.setPassword(encoder.encode("Applicant@123")); applicant.setRole(Role.APPLICANT); users.save(applicant);
   String[][] seed={
    {"CSE","B.E. Computer Science and Engineering","BE","Computer Science","4 years","60"},
    {"ECE","B.E. Electronics and Communication Engineering","BE","Electronics","4 years","45"},
    {"EEE","B.E. Electrical and Electronics Engineering","BE","Electrical","4 years","45"},
    {"AI","B.Tech Artificial Intelligence and Data Science","BTech","AI & DS","4 years","60"},
    {"IT","B.Tech Information Technology","BTech","Information Technology","4 years","60"},
    {"BCOM","B.Com","UG","Commerce","3 years","80"},
    {"BBA","BBA","UG","Management","3 years","80"},
    {"MSCDS","M.Sc Data Science","PG","Data Science","2 years","40"}
   };
   Course first=null;
   for(String[] s:seed){ Course c=new Course(); c.setCode(s[0]); c.setName(s[1]); c.setDegreeType(s[2]); c.setDepartment(s[3]); c.setDuration(s[4]); c.setTotalSeats(Integer.parseInt(s[5])); c.setAvailableSeats(Integer.parseInt(s[5])); c.setMinimumPercentage(50d); c.setEligibilityCriteria("Candidate must meet the stated academic qualification requirements."); c.setDescription("Demo program in "+s[3]); if(first==null) first=c; courses.save(c);}
   Application app=new Application(); app.setApplicant(applicant); app.setCourse(first); app.setApplicationNumber("ADM-2027-000001"); app.setStatus(ApplicationStatus.SUBMITTED); app.setFullName("Arjun Kumar"); app.setPercentage(88.5); app.setEntranceScore(92d); app.setQualification("Higher Secondary"); app.setSchoolName("Demo Public School"); app.setYearOfPassing(2026); app.setEligible(true); apps.save(app);
   Payment p=new Payment(); p.setApplication(app); p.setTransactionId("DEMO-"+System.currentTimeMillis()); p.setPaymentType("APPLICATION_FEE"); p.setMethod("UPI DEMO"); p.setAmount(new BigDecimal("500")); p.setStatus(PaymentStatus.COMPLETED); payments.save(p);
   Scholarship sh=new Scholarship(); sh.setName("Merit Excellence Scholarship"); sh.setEligibility("Percentage 85% or above"); sh.setAmount(new BigDecimal("25000")); sh.setDeadline(LocalDate.now().plusMonths(3)); sh.setActive(true); scholarships.save(sh);
   Notification n=new Notification(); n.setRecipient(applicant); n.setMessage("Your application ADM-2027-000001 was submitted successfully."); notifications.save(n);
  };
 }
}
