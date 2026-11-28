package com.admission.repository;
import com.admission.entity.ApplicationNote;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NoteRepository extends JpaRepository<ApplicationNote,Long>{}
