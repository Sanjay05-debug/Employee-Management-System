
package com.employee.management.controller;

import com.employee.management.repository.EmployeeRepository;
import com.employee.management.repository.DepartmentRepository;
import com.employee.management.repository.AttendanceRepository;
import com.employee.management.repository.LeaveRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final AttendanceRepository attendanceRepository;
    private final LeaveRepository leaveRepository;

    public DashboardController(
            EmployeeRepository employeeRepository,
            DepartmentRepository departmentRepository,
            AttendanceRepository attendanceRepository,
            LeaveRepository leaveRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.attendanceRepository = attendanceRepository;
        this.leaveRepository = leaveRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalEmployees",
                employeeRepository.count());

        model.addAttribute("totalDepartments",
                departmentRepository.count());

        model.addAttribute("totalAttendance",
                attendanceRepository.count());

        model.addAttribute("totalLeaves",
                leaveRepository.count());
        long employees = employeeRepository.count();
        long departments = departmentRepository.count();
        long attendance = attendanceRepository.count();
        long leaves = leaveRepository.count();

        long maxCount = Math.max(
                Math.max(employees, departments),
                Math.max(attendance, leaves)
        );

        model.addAttribute("employeeWidth",
                maxCount == 0 ? 0 : employees * 100.0 / maxCount);

        model.addAttribute("departmentWidth",
                maxCount == 0 ? 0 : departments * 100.0 / maxCount);

        model.addAttribute("attendanceWidth",
                maxCount == 0 ? 0 : attendance * 100.0 / maxCount);

        model.addAttribute("leaveWidth",
                maxCount == 0 ? 0 : leaves * 100.0 / maxCount);

        return "dashboard";
    }
}
