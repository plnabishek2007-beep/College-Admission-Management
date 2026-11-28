package com.admission.repository;
import com.admission.entity.Notification;
import com.admission.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NotificationRepository extends JpaRepository<Notification,Long>{ List<Notification> findByRecipientOrderByCreatedAtDesc(User recipient);}
