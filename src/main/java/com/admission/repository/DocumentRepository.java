package com.admission.repository;
import com.admission.entity.Document;
import com.admission.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DocumentRepository extends JpaRepository<Document,Long>{ List<Document> findByApplication(Application application);}
