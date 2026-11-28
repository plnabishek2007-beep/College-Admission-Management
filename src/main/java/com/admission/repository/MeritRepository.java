package com.admission.repository;
import com.admission.entity.MeritListEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MeritRepository extends JpaRepository<MeritListEntry,Long>{ List<MeritListEntry> findByCourseIdOrderByRankPositionAsc(Long courseId); void deleteByCourseId(Long courseId);}
