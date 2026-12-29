
package com.employee.management.repository;

import com.employee.management.LeaveEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository
        extends JpaRepository<LeaveEntity, Integer> {
}
