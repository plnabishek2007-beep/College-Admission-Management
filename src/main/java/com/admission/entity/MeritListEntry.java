package com.admission.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="merit_entries", uniqueConstraints=@UniqueConstraint(columnNames={"application_id","course_id"}))
public class MeritListEntry {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @ManyToOne(optional=false) private Course course;
 private Integer rankPosition; private Double academicScore, entranceScore, additionalScore, totalScore;
 private String selectionStatus="PENDING"; private Instant generatedAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public Course getCourse(){return course;} public void setCourse(Course v){course=v;}
 public Integer getRankPosition(){return rankPosition;} public void setRankPosition(Integer v){rankPosition=v;}
 public Double getAcademicScore(){return academicScore;} public void setAcademicScore(Double v){academicScore=v;}
 public Double getEntranceScore(){return entranceScore;} public void setEntranceScore(Double v){entranceScore=v;}
 public Double getAdditionalScore(){return additionalScore;} public void setAdditionalScore(Double v){additionalScore=v;}
 public Double getTotalScore(){return totalScore;} public void setTotalScore(Double v){totalScore=v;}
 public String getSelectionStatus(){return selectionStatus;} public void setSelectionStatus(String v){selectionStatus=v;}
 public Instant getGeneratedAt(){return generatedAt;} public void setGeneratedAt(Instant v){generatedAt=v;}
}
