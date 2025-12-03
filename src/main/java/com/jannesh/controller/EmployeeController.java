package com.jannesh.controller;

import com.jannesh.service.EmployeeService;
import com.jannesh.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/save-employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.saveEmployee(employeeDTO);
    }

    @GetMapping("/get-employee/{empId}")
    public EmployeeDTO getEmployee(@PathVariable("empId") Long empId) {
        return employeeService.getEmployee(empId);
    }

    @PutMapping("/update-employee")
    public EmployeeDTO updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.updateEmployee(employeeDTO);
    }

    @DeleteMapping("/delete-employee/{empId}")
    public void deleteEmployee(@PathVariable("empId") Long empId) {
        employeeService.deleteEmployee(empId);
    }

}
