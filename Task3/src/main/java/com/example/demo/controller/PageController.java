package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@Controller
public class PageController {

    @Autowired
    private EmployeeService service;

    // Home Page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Open Create Page
    @GetMapping("/createPage")
    public String createPage(Model model) {

        model.addAttribute("employee", new Employee());

        return "create";
    }

    // Save Employee
    @PostMapping("/save")
    public String saveEmployee(@Valid Employee employee,
                               BindingResult result,
                               Model model) {

        if (result.hasErrors()) {
            return "create";
        }

        service.saveEmployee(employee);

        return "createSuccess";
    }

    // Display Employees
    @GetMapping("/displayPage")
    public String displayEmployees(Model model) {

        List<Employee> employees = service.getAllEmployees();

        model.addAttribute("employees", employees);

        return "display";
    }

    // Open Raise Salary Page
    @GetMapping("/raisePage")
    public String raisePage() {

        return "raiseSalary";
    }

    // Raise Salary
    @PostMapping("/raiseSalary")
    public String raiseSalary(String name,
                              int percentage,
                              Model model) {

        if (percentage < 1 || percentage > 10) {

            model.addAttribute("error",
                    "Percentage must be between 1 and 10");

            return "raiseSalary";
        }

        Employee employee = service.raiseSalary(name, percentage);

        if (employee == null) {

            model.addAttribute("error",
                    "Employee not found");

            return "raiseSalary";
        }

        return "raiseSuccess";
    }

    // Exit Page
    @GetMapping("/exit")
    public String exit() {

        return "exit";
    }

}