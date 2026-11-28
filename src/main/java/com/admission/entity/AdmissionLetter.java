package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="admission_letters")
public class AdmissionLetter {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) private Application application;
 @Column(unique=true,nullable=false) private String letterNumber;
 private Instant issuedAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public String getLetterNumber(){return letterNumber;} public void setLetterNumber(String v){letterNumber=v;} public Instant getIssuedAt(){return issuedAt;} public void setIssuedAt(Instant v){issuedAt=v;}
}
