
package com.employee.management.controller;

import com.employee.management.LeaveEntity;
import com.employee.management.service.LeaveService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping
    public String listLeaves(Model model) {
        model.addAttribute("leaves", leaveService.getAllLeaves());
        return "leaves";
    }

    @GetMapping("/add")
    public String addLeaveForm(Model model) {
        model.addAttribute("leave", new LeaveEntity());
        return "add-leave";
    }

    @PostMapping("/save")
    public String saveLeave(@ModelAttribute LeaveEntity leave) {
        leaveService.saveLeave(leave);
        return "redirect:/leaves";
    }

    @PostMapping("/delete/{id}")
    public String deleteLeave(@PathVariable int id) {
        leaveService.deleteLeave(id);
        return "redirect:/leaves";
    }
}
