package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="seat_allocations", uniqueConstraints=@UniqueConstraint(columnNames={"application_id","course_id"}))
public class SeatAllocation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @ManyToOne(optional=false) private Course course;
 private boolean enrolled=false; private Instant allocatedAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public Course getCourse(){return course;} public void setCourse(Course v){course=v;} public boolean isEnrolled(){return enrolled;} public void setEnrolled(boolean v){enrolled=v;}
 public Instant getAllocatedAt(){return allocatedAt;} public void setAllocatedAt(Instant v){allocatedAt=v;}
}
