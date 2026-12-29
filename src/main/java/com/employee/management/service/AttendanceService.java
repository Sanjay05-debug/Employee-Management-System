package com.employee.management.service;

import com.employee.management.AttendanceEntity;
import com.employee.management.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<AttendanceEntity> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public AttendanceEntity saveAttendance(AttendanceEntity attendance) {
        return attendanceRepository.save(attendance);
    }

    public void deleteAttendance(int id) {
        attendanceRepository.deleteById(id);
    }
}