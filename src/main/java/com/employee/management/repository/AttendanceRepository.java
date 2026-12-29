package com.employee.management.repository;

import com.employee.management.AttendanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository
        extends JpaRepository<AttendanceEntity, Integer> {
}