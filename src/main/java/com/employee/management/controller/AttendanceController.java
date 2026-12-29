package com.employee.management.controller;

import com.employee.management.AttendanceEntity;
import com.employee.management.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public String listAttendance(Model model) {
        model.addAttribute("attendance",
                attendanceService.getAllAttendance());
        return "attendance";
    }

    @GetMapping("/add")
    public String addAttendanceForm(Model model) {
        model.addAttribute("attendance", new AttendanceEntity());
        return "add-attendance";
    }

    @PostMapping("/save")
    public String saveAttendance(
            @ModelAttribute AttendanceEntity attendance) {
        attendanceService.saveAttendance(attendance);
        return "redirect:/attendance";
    }

    @PostMapping("/delete/{id}")
    public String deleteAttendance(@PathVariable int id) {
        attendanceService.deleteAttendance(id);
        return "redirect:/attendance";
    }
}