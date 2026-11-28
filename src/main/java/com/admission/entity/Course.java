package com.admission.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String code;
 @Column(nullable=false) private String name;
 private String degreeType,department,duration,eligibilityCriteria;
 @Column(length=4000) private String description;
 private Double minimumPercentage=50d;
 private Integer totalSeats=60, availableSeats=60;
 private BigDecimal applicationFee=new BigDecimal("500"), tuitionFee=new BigDecimal("75000");
 private boolean active=true; private Instant createdAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCode(){return code;} public void setCode(String v){code=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getDegreeType(){return degreeType;} public void setDegreeType(String v){degreeType=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getDuration(){return duration;} public void setDuration(String v){duration=v;}
 public String getEligibilityCriteria(){return eligibilityCriteria;} public void setEligibilityCriteria(String v){eligibilityCriteria=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public Double getMinimumPercentage(){return minimumPercentage;} public void setMinimumPercentage(Double v){minimumPercentage=v;}
 public Integer getTotalSeats(){return totalSeats;} public void setTotalSeats(Integer v){totalSeats=v;}
 public Integer getAvailableSeats(){return availableSeats;} public void setAvailableSeats(Integer v){availableSeats=v;}
 public BigDecimal getApplicationFee(){return applicationFee;} public void setApplicationFee(BigDecimal v){applicationFee=v;}
 public BigDecimal getTuitionFee(){return tuitionFee;} public void setTuitionFee(BigDecimal v){tuitionFee=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
