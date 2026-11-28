package com.admission.repository;
import com.admission.entity.WaitlistEntry;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WaitlistRepository extends JpaRepository<WaitlistEntry,Long>{}
