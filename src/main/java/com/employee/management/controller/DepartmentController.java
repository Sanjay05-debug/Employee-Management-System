
package com.employee.management.controller;

import com.employee.management.DepartmentEntity;
import com.employee.management.service.DepartmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments",
                departmentService.getAllDepartments());
        return "departments";
    }

    @GetMapping("/add")
    public String addDepartmentForm(Model model) {
        model.addAttribute("department", new DepartmentEntity());
        return "add-department";
    }

    @PostMapping("/save")
    public String saveDepartment(
            @ModelAttribute DepartmentEntity department) {
        departmentService.saveDepartment(department);
        return "redirect:/departments";
    }

    @PostMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id) {
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }
}
