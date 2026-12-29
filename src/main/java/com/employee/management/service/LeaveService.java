
package com.employee.management.service;

import com.employee.management.LeaveEntity;
import com.employee.management.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;

    public LeaveService(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    public List<LeaveEntity> getAllLeaves() {
        return leaveRepository.findAll();
    }

    public LeaveEntity saveLeave(LeaveEntity leave) {
        return leaveRepository.save(leave);
    }

    public void deleteLeave(int id) {
        leaveRepository.deleteById(id);
    }
}
