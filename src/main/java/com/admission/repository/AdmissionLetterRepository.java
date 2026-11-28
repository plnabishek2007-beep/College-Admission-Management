package com.admission.repository;
import com.admission.entity.AdmissionLetter;
import com.admission.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AdmissionLetterRepository extends JpaRepository<AdmissionLetter,Long>{ Optional<AdmissionLetter> findByApplication(Application application);}
