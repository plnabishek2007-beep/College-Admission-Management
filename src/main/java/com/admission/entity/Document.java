package com.admission.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="documents")
public class Document {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @Column(nullable=false) private String documentType;
 @Column(nullable=false) private String originalName;
 @Column(nullable=false) private String storedName;
 private String contentType; private Long sizeBytes;
 @Enumerated(EnumType.STRING) private DocumentStatus status=DocumentStatus.PENDING;
 @Column(length=2000) private String remarks;
 private Instant uploadedAt=Instant.now(), verifiedAt;
 @ManyToOne private User verifiedBy;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public String getDocumentType(){return documentType;} public void setDocumentType(String v){documentType=v;}
 public String getOriginalName(){return originalName;} public void setOriginalName(String v){originalName=v;}
 public String getStoredName(){return storedName;} public void setStoredName(String v){storedName=v;}
 public String getContentType(){return contentType;} public void setContentType(String v){contentType=v;}
 public Long getSizeBytes(){return sizeBytes;} public void setSizeBytes(Long v){sizeBytes=v;}
 public DocumentStatus getStatus(){return status;} public void setStatus(DocumentStatus v){status=v;}
 public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
 public Instant getUploadedAt(){return uploadedAt;} public void setUploadedAt(Instant v){uploadedAt=v;}
 public Instant getVerifiedAt(){return verifiedAt;} public void setVerifiedAt(Instant v){verifiedAt=v;}
 public User getVerifiedBy(){return verifiedBy;} public void setVerifiedBy(User v){verifiedBy=v;}
}
