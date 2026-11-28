package com.admission.repository;
import com.admission.entity.SeatAllocation;
import com.admission.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface SeatAllocationRepository extends JpaRepository<SeatAllocation,Long>{ Optional<SeatAllocation> findByApplication(Application application);}
