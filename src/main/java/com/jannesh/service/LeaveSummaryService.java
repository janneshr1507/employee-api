package com.jannesh.service;

import com.jannesh.dto.LeaveSummaryDTO;
import com.jannesh.dto.LeaveApplicationDTO;
import com.jannesh.entity.Employee;
import com.jannesh.entity.LeaveSummary;
import com.jannesh.entity.LeaveApplication;
import com.jannesh.repository.EmployeeRepository;
import com.jannesh.repository.LeaveSummaryRepository;
import com.jannesh.repository.LeaveApplicationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LeaveSummaryService {
    private final EmployeeRepository employeeRepo;
    private final LeaveSummaryRepository leaveSummaryRepo;
    private final ModelMapper modelMapper;

    public void saveLeaveSummary(Long empId) {
        Employee employee = employeeRepo.findById(empId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find employee with the given empId"));
        String designation = employee.getDesignation();
        LeaveSummary leaveSummary = new LeaveSummary();
        if(designation.equals("trainee")) {
            leaveSummary.setEmpId(empId);
            leaveSummary.setTotalLeaveCount(10);
            leaveSummary.setLeaveBalance(10);
        } else if(designation.equals("software engineer")) {
            leaveSummary.setEmpId(empId);
            leaveSummary.setTotalLeaveCount(12);
            leaveSummary.setLeaveBalance(12);
        }
        leaveSummaryRepo.save(leaveSummary);
    }

    public LeaveSummaryDTO getLeaveSummary(Long empId) {
        LeaveSummary fetchedLeaveSummary = leaveSummaryRepo.findByEmpId(empId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find leave summary with the given empId"));
        return modelMapper.map(fetchedLeaveSummary, LeaveSummaryDTO.class);
    }

    public void deleteLeaveSummary(Long empId) {
        LeaveSummary fetchedLeaveSummary = leaveSummaryRepo.findByEmpId(empId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find leave summary with the given empId"));
        leaveSummaryRepo.deleteByEmpId(empId);
    }

    public void updateLeaveSummary(Long empId, String fromDestination, String toDesignation) {
        Optional<LeaveSummary> leaveOpt = leaveSummaryRepo.findByEmpId(empId);
        if(leaveOpt.isEmpty()) {
            throw new EntityNotFoundException("Unable to update leaves when designation changed");
        }
        LeaveSummary leaveSummary = leaveOpt.get();
        if(fromDestination.equals("trainee") && toDesignation.equals("software-engineer")) {
            int totalLeaves = leaveSummary.getTotalLeaveCount() + 2;
            int leaveBalance = leaveSummary.getLeaveBalance() + 2;
            leaveSummary.setTotalLeaveCount(totalLeaves);
            leaveSummary.setLeaveBalance(leaveBalance);
            leaveSummaryRepo.save(leaveSummary);
        }
    }
}
