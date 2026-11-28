package com.admission.repository;
import com.admission.entity.Payment;
import com.admission.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PaymentRepository extends JpaRepository<Payment,Long>{ List<Payment> findByApplication(Application application);}
