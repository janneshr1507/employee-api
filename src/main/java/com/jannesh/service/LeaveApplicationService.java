package com.jannesh.service;

import com.jannesh.dto.LeaveApplicationDTO;
import com.jannesh.entity.LeaveSummary;
import com.jannesh.entity.LeaveApplication;
import com.jannesh.repository.LeaveApplicationRepository;
import com.jannesh.repository.LeaveSummaryRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveApplicationService {
    private final LeaveSummaryRepository leaveSummaryRepo;
    private final LeaveApplicationRepository leaveApplicationRepo;
    private final ModelMapper modelMapper;

    public LeaveApplicationDTO applyLeave(LeaveApplicationDTO leaveApplicationDTO) {
        LeaveSummary fetchedLeaveSummary = leaveSummaryRepo.findByEmpId(leaveApplicationDTO.getEmpId())
                .orElseThrow(() -> new EntityNotFoundException("Unable to find employee with the given empId"));
        if (fetchedLeaveSummary.getLeaveBalance() < leaveApplicationDTO.getLeaveCount()) {
            leaveApplicationDTO.setStatus("Rejected");
            leaveApplicationDTO.setStatusReason("Leave count is less. You can apply un-paid leaves");
        } else {
            fetchedLeaveSummary.setLeavesConsumed(fetchedLeaveSummary.getLeavesConsumed() + leaveApplicationDTO.getLeaveCount());
            fetchedLeaveSummary.setLeaveBalance(fetchedLeaveSummary.getLeaveBalance() - leaveApplicationDTO.getLeaveCount());
            leaveSummaryRepo.save(fetchedLeaveSummary);
            leaveApplicationDTO.setStatus("Pending");
            leaveApplicationDTO.setStatusReason("We believe everyone must take a leave once in a while");
        }
        LeaveApplication savedLeaveApplication = leaveApplicationRepo.save(modelMapper.map(leaveApplicationDTO, LeaveApplication.class));
        return modelMapper.map(savedLeaveApplication, LeaveApplicationDTO.class);
    }

    public LeaveApplicationDTO updateLeave(LeaveApplicationDTO leaveApplicationDTO) {
        LeaveApplication fetchedLeaveApplication = leaveApplicationRepo.findById(leaveApplicationDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException("Unable to find leave application with the given leaveAppId"));
        if (!fetchedLeaveApplication.getStatus().equals("Pending")) {
            throw new RuntimeException("Unable to update leave because leave with only pending status can be updated");
        } else {
            if (leaveApplicationDTO.getLeaveCount() != fetchedLeaveApplication.getLeaveCount()) {
                fetchedLeaveApplication.setLeaveCount(leaveApplicationDTO.getLeaveCount());
            }
            if (!leaveApplicationDTO.getLeaveReason().equals(fetchedLeaveApplication.getLeaveReason())) {
                fetchedLeaveApplication.setLeaveReason(leaveApplicationDTO.getLeaveReason());
            }
        }
        return modelMapper.map(leaveApplicationRepo.save(fetchedLeaveApplication), LeaveApplicationDTO.class);
    }

    public void deleteLeave(Long leaveAppId) {
        LeaveApplication fetchedLeaveApplication = leaveApplicationRepo.findById(leaveAppId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find leave application with the given leaveAppId"));
        leaveApplicationRepo.deleteById(leaveAppId);
    }

    public LeaveApplicationDTO getLeave(Long leaveAppId) {
        LeaveApplication fetchedLeaveApplication = leaveApplicationRepo.findById(leaveAppId)
                .orElseThrow(() -> new EntityNotFoundException("Unable to find leave application with the given leaveAppId"));
        return modelMapper.map(fetchedLeaveApplication, LeaveApplicationDTO.class);
    }
}
