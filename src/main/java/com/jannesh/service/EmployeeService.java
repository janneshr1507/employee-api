package com.jannesh.service;

import com.jannesh.dto.EmployeeDTO;
import com.jannesh.entity.Employee;
import com.jannesh.entity.LeaveSummary;
import com.jannesh.repository.EmployeeRepository;
import com.jannesh.repository.LeaveSummaryRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final ModelMapper modelMapper;
    private final EmployeeRepository employeeRepo;
    private final LeaveSummaryService leaveSummaryService;

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        Employee employee = modelMapper.map(employeeDTO, Employee.class);
        Employee savedEmployee = employeeRepo.save(employee);
        System.out.println(savedEmployee.toString());
        leaveSummaryService.saveLeaveSummary(savedEmployee.getId());
        return modelMapper.map(savedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO getEmployee(Long empId) {
        Employee fetchedEmployee = findById(empId);
        return modelMapper.map(fetchedEmployee, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployee(EmployeeDTO employeeDTO) {
        Employee fetchedEmployee = findById(employeeDTO.getId());
        if(!employeeDTO.getDesignation().equals(fetchedEmployee.getDesignation())) {
            leaveSummaryService.updateLeaveSummary(fetchedEmployee.getId(), fetchedEmployee.getDesignation(), employeeDTO.getDesignation());
        }
        modelMapper.map(employeeDTO, fetchedEmployee);
        Employee updatedEmployee = employeeRepo.save(fetchedEmployee);
        return modelMapper.map(updatedEmployee, EmployeeDTO.class);
    }

    public void deleteEmployee(Long empId) {
        leaveSummaryService.deleteLeaveSummary(empId);
        employeeRepo.deleteById(empId);
    }

    public Employee findById(Long empId) {
        return employeeRepo.findById(empId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find employee with the given empId"));
    }
}
