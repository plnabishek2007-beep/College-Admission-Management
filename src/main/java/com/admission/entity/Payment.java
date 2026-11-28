package com.admission.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Application application;
 @Column(unique=true,nullable=false) private String transactionId;
 private String paymentType,method;
 private BigDecimal amount;
 @Enumerated(EnumType.STRING) private PaymentStatus status=PaymentStatus.PENDING;
 private Instant createdAt=Instant.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Application getApplication(){return application;} public void setApplication(Application v){application=v;}
 public String getTransactionId(){return transactionId;} public void setTransactionId(String v){transactionId=v;}
 public String getPaymentType(){return paymentType;} public void setPaymentType(String v){paymentType=v;}
 public String getMethod(){return method;} public void setMethod(String v){method=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public PaymentStatus getStatus(){return status;} public void setStatus(PaymentStatus v){status=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
}
