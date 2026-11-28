package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="application_notes")
public class ApplicationNote {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @ManyToOne(optional=false) private User author;
 @Column(length=4000,nullable=false) private String note;
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public User getAuthor(){return author;} public void setAuthor(User v){author=v;} public String getNote(){return note;} public void setNote(String v){note=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
