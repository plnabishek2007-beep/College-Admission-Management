package com.admission.repository;
import com.admission.entity.Application;
import com.admission.entity.ApplicationStatus;
import com.admission.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ApplicationRepository extends JpaRepository<Application,Long>{
 List<Application> findByApplicant(User applicant);
 List<Application> findByStatus(ApplicationStatus status);
 List<Application> findByCourseId(Long courseId);
}
