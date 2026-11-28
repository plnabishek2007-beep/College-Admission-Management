package com.admission.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="status_history")
public class StatusHistory {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @Enumerated(EnumType.STRING) private ApplicationStatus fromStatus,toStatus;
 @ManyToOne private User changedBy;
 @Column(length=2000) private String remark; private Instant changedAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public ApplicationStatus getFromStatus(){return fromStatus;} public void setFromStatus(ApplicationStatus v){fromStatus=v;}
 public ApplicationStatus getToStatus(){return toStatus;} public void setToStatus(ApplicationStatus v){toStatus=v;}
 public User getChangedBy(){return changedBy;} public void setChangedBy(User v){changedBy=v;}
 public String getRemark(){return remark;} public void setRemark(String v){remark=v;}
 public Instant getChangedAt(){return changedAt;} public void setChangedAt(Instant v){changedAt=v;}
}
