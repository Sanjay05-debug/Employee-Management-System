
package com.employee.management.controller;

import com.employee.management.EmployeeEntity;
import com.employee.management.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees",
                employeeService.getAllEmployees());
        return "employees";
    }

    @GetMapping("/add")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(
            @ModelAttribute EmployeeEntity employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // EDIT EMPLOYEE FORM
    @GetMapping("/edit/{id}")
    public String editEmployeeForm(
            @PathVariable int id, Model model) {

        EmployeeEntity employee =
                employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);

        return "edit-employee";
    }

    // UPDATE EMPLOYEE
    @PostMapping("/update/{id}")
    public String updateEmployee(
            @PathVariable int id,
            @ModelAttribute EmployeeEntity employee) {

        employee.setEmployeeId(id);
        employeeService.saveEmployee(employee);

        return "redirect:/employees";
    }

    // DELETE EMPLOYEE
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}
