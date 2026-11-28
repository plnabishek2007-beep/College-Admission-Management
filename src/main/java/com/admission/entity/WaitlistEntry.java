package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="waitlist_entries")
public class WaitlistEntry {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 private Integer waitlistPosition; private boolean offered; private Instant createdAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public Integer getWaitlistPosition(){return waitlistPosition;} public void setWaitlistPosition(Integer v){waitlistPosition=v;}
 public boolean isOffered(){return offered;} public void setOffered(boolean v){offered=v;} public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
