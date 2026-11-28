package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="application_scholarships")
public class ApplicationScholarship {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @ManyToOne(optional=false) private Scholarship scholarship;
 @Enumerated(EnumType.STRING) private ScholarshipStatus status=ScholarshipStatus.PENDING;
 private Instant appliedAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public Scholarship getScholarship(){return scholarship;} public void setScholarship(Scholarship v){scholarship=v;}
 public ScholarshipStatus getStatus(){return status;} public void setStatus(ScholarshipStatus v){status=v;}
 public Instant getAppliedAt(){return appliedAt;} public void setAppliedAt(Instant v){appliedAt=v;}
}
