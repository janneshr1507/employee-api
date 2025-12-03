package com.jannesh.controller;

import com.jannesh.dto.LeaveApplicationDTO;
import com.jannesh.service.LeaveApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class LeaveApplicationController {
    private final LeaveApplicationService leaveApplicationService;

    @PostMapping("/apply-leave")
    public LeaveApplicationDTO applyLeave(@RequestBody LeaveApplicationDTO leaveApplicationDTO) {
        return leaveApplicationService.applyLeave(leaveApplicationDTO);
    }

    @PutMapping("/update-leave")
    public LeaveApplicationDTO updateLeave(@RequestBody LeaveApplicationDTO leaveApplicationDTO) {
        return leaveApplicationService.updateLeave(leaveApplicationDTO);
    }

    @DeleteMapping("/delete-leave")
    public void deleteLeave(@PathVariable("leaveAppId") Long leaveAppId) {
        leaveApplicationService.deleteLeave(leaveAppId);
    }

    public LeaveApplicationDTO getLeave(@PathVariable("leaveAppId") Long leaveAppId) {
        return leaveApplicationService.getLeave(leaveAppId);
    }
}
