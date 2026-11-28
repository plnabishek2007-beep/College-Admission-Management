package com.admission.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity @Table(name="applications", indexes=@Index(name="idx_application_number", columnList="applicationNumber"))
public class Application {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User applicant;
 @ManyToOne(optional=false) private Course course;
 @Column(unique=true,nullable=false) private String applicationNumber;
 @Enumerated(EnumType.STRING) private ApplicationStatus status=ApplicationStatus.DRAFT;
 private String fullName,gender,phone,address,city,state,postalCode,nationality;
 private LocalDate dateOfBirth;
 private String qualification,schoolName,boardUniversity; private Integer yearOfPassing;
 private Double percentage,entranceScore; private String entranceName,subjectInformation;
 private String adminNotes;
 private Instant createdAt=Instant.now(), updatedAt=Instant.now();
 private Boolean eligible;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public User getApplicant(){return applicant;} public void setApplicant(User v){applicant=v;}
 public Course getCourse(){return course;} public void setCourse(Course v){course=v;}
 public String getApplicationNumber(){return applicationNumber;} public void setApplicationNumber(String v){applicationNumber=v;}
 public ApplicationStatus getStatus(){return status;} public void setStatus(ApplicationStatus v){status=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getState(){return state;} public void setState(String v){state=v;}
 public String getPostalCode(){return postalCode;} public void setPostalCode(String v){postalCode=v;}
 public String getNationality(){return nationality;} public void setNationality(String v){nationality=v;}
 public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public String getQualification(){return qualification;} public void setQualification(String v){qualification=v;}
 public String getSchoolName(){return schoolName;} public void setSchoolName(String v){schoolName=v;}
 public String getBoardUniversity(){return boardUniversity;} public void setBoardUniversity(String v){boardUniversity=v;}
 public Integer getYearOfPassing(){return yearOfPassing;} public void setYearOfPassing(Integer v){yearOfPassing=v;}
 public Double getPercentage(){return percentage;} public void setPercentage(Double v){percentage=v;}
 public Double getEntranceScore(){return entranceScore;} public void setEntranceScore(Double v){entranceScore=v;}
 public String getEntranceName(){return entranceName;} public void setEntranceName(String v){entranceName=v;}
 public String getSubjectInformation(){return subjectInformation;} public void setSubjectInformation(String v){subjectInformation=v;}
 public String getAdminNotes(){return adminNotes;} public void setAdminNotes(String v){adminNotes=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
 public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant v){updatedAt=v;}
 public Boolean getEligible(){return eligible;} public void setEligible(Boolean v){eligible=v;}
}
