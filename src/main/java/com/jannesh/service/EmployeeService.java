package com.jannesh.service;

import com.jannesh.dto.EmployeeDTO;
import com.jannesh.entity.Employee;
import com.jannesh.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final ModelMapper modelMapper;
    private final EmployeeRepository employeeRepo;
    private final LeaveSummaryService leaveSummaryService;

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        assignSalaryToEmployee(employee);
        Employee savedEmployee = employeeRepo.save(employee);
        leaveSummaryService.saveLeaveSummary(savedEmployee.getId());
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO getEmployee(Long empId) {
        Employee fetchedEmployee = findById(empId);
        return modelMapper.map(fetchedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) {
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        Employee fetchedEmployee = findById(employeeDTO.getId());
        if(!employee.getDesignation().equals(fetchedEmployee.getDesignation())) {
            leaveSummaryService.updateLeaveSummary(fetchedEmployee.getId(), fetchedEmployee.getDesignation(), employee.getDesignation());
            assignSalaryToEmployee(employee);
        }
        modelMapper.map(employee, fetchedEmployee);
        Employee updatedEmployee = employeeRepo.save(fetchedEmployee);
        return modelMapper.map(updatedEmployee, EmployeeDTO.class);
    }

    public void deleteEmployee(Long empId) {
        leaveSummaryService.deleteLeaveSummary(empId);
        employeeRepo.deleteById(empId);
    }

    public void assignSalaryToEmployee(Employee employee) {
        switch (employee.getDesignation()) {
            case "trainee" -> employee.setSalary(25000);
            case "software-engineer" -> employee.setSalary(30000);
            case "senior-software-engineer" -> employee.setSalary(35000);
            case "team-lead" -> employee.setSalary(40000);
            case "manager" -> employee.setSalary(50000);
            default -> employee.setSalary(20000);
        }
    }

    public Employee findById(Long empId) {
        return employeeRepo.findById(empId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find employee with the given empId"));
    }
}
